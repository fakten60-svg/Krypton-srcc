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

public class 8s extends 0L {
   private final 4j 7;
   private final 4h 7S;
   private final int 0;
   private final float 1;
   private final 2l 0a;
   private final 2l 3;
   private final 2l 02;
   private final float 5;
   private float 4;
   private static final long a = dev.krypton.d.a(-6526797962145948679L, -5417464860538708946L, MethodHandles.lookup().lookupClass()).a(202322779777272L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[101];
   private static final String[] k = new String[101];

   public _s/* $VF was: 8s*/(5M param1, 4j param2, long param3, short param5, 4h param6, int param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 3
      // 001: bipush 16
      // 003: lshl
      // 004: iload 5
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 48
      // 00c: lushr
      // 00d: lor
      // 00e: getstatic dev/krypton/8s.a J
      // 011: lxor
      // 012: lstore 8
      // 014: lload 8
      // 016: dup2
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46867 ]
      // 01a: lxor
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46868 ]
      // 01e: land
      // 01f: lstore 10
      // 021: dup2
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46869 ]
      // 025: lxor
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46870 ]
      // 029: land
      // 02a: lstore 12
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46871 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46872 ]
      // 034: land
      // 035: lstore 14
      // 037: pop2
      // 038: aload 0
      // 039: aload 1
      // 03a: aload 2
      // 03b: lload 10
      // 03d: iload 7
      // 03f: invokespecial dev/krypton/0L.<init> (Ldev/krypton/5M;Ldev/krypton/4q;JI)V
      // 042: aload 0
      // 043: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5510 ]
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46873 ]
      // 048: lload 8
      // 04a: lxor
      // 04b: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: putfield dev/krypton/8s.0 I
      // 053: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 056: aload 0
      // 057: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 892 ]
      // 059: putfield dev/krypton/8s.1 F
      // 05c: astore 16
      // 05e: aload 0
      // 05f: new dev/krypton/2l
      // 062: dup
      // 063: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5511 ]
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46874 ]
      // 068: lload 8
      // 06a: lxor
      // 06b: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5512 ]
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46875 ]
      // 075: lload 8
      // 077: lxor
      // 078: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: lload 14
      // 07f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5513 ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46876 ]
      // 084: lload 8
      // 086: lxor
      // 087: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: invokespecial dev/krypton/2l.<init> (IIJI)V
      // 08f: putfield dev/krypton/8s.0a Ldev/krypton/2l;
      // 092: aload 0
      // 093: new dev/krypton/2l
      // 096: dup
      // 097: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5514 ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46877 ]
      // 09c: lload 8
      // 09e: lxor
      // 09f: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5515 ]
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46878 ]
      // 0a9: lload 8
      // 0ab: lxor
      // 0ac: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: lload 14
      // 0b3: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5516 ]
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46879 ]
      // 0b8: lload 8
      // 0ba: lxor
      // 0bb: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: invokespecial dev/krypton/2l.<init> (IIJI)V
      // 0c3: putfield dev/krypton/8s.3 Ldev/krypton/2l;
      // 0c6: aload 0
      // 0c7: new dev/krypton/2l
      // 0ca: dup
      // 0cb: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5517 ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46880 ]
      // 0d0: lload 8
      // 0d2: lxor
      // 0d3: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5518 ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46881 ]
      // 0dd: lload 8
      // 0df: lxor
      // 0e0: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: lload 14
      // 0e7: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5519 ]
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46882 ]
      // 0ec: lload 8
      // 0ee: lxor
      // 0ef: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: invokespecial dev/krypton/2l.<init> (IIJI)V
      // 0f7: putfield dev/krypton/8s.02 Ldev/krypton/2l;
      // 0fa: aload 0
      // 0fb: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 893 ]
      // 0fd: aload 16
      // 0ff: ifnull 13e
      // 102: putfield dev/krypton/8s.5 F
      // 105: aload 0
      // 106: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 894 ]
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46883 ]
      // 10b: lload 8
      // 10d: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 0
      // 113: aload 2
      // 114: putfield dev/krypton/8s.7 Ldev/krypton/4j;
      // 117: aload 0
      // 118: aload 6
      // 11a: putfield dev/krypton/8s.7S Ldev/krypton/4h;
      // 11d: aload 0
      // 11e: aload 2
      // 11f: lload 12
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46884 ]
      // 124: lload 8
      // 126: invokedynamic S (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ifeq 141
      // 12e: goto 135
      // 131: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 134: athrow
      // 135: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 895 ]
      // 137: goto 13e
      // 13a: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13d: athrow
      // 13e: goto 143
      // 141: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 896 ]
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46885 ]
      // 146: lload 8
      // 148: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: return
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] var1) {
      3h var4 = (3h)var1[0];
      long var2 = (Long)var1[3];
      float var5 = (Float)var1[4];
      long var6 = (var2 ^ (long)Constants.cl<"c",46886>()) & (long)Constants.cl<"c",46887>();
      long var8 = (var2 ^ (long)Constants.cl<"c",46888>()) & (long)Constants.cl<"c",46889>();
      long var10 = (var2 ^ (long)Constants.cl<"c",46890>()) & (long)Constants.cl<"c",46891>();
      long var12 = (var2 ^ (long)Constants.cl<"c",46892>()) & (long)Constants.cl<"c",46893>();
      long var14 = (var2 ^ (long)Constants.cl<"c",46894>()) & (long)Constants.cl<"c",46895>();
      long var16 = (var2 ^ (long)Constants.cl<"c",46896>()) & (long)Constants.cl<"c",46897>();
      long var18 = (var2 ^ (long)Constants.cl<"c",46898>()) & (long)Constants.cl<"c",46899>();
      long var20 = (var2 ^ (long)Constants.cl<"c",46900>()) & (long)Constants.cl<"c",46901>();
      long var22 = (var2 ^ (long)Constants.cl<"c",46902>()) & (long)Constants.cl<"c",46903>();
      long var24 = (var2 ^ (long)Constants.cl<"c",46904>()) & (long)Constants.cl<"c",46905>();
      long var26 = (var2 ^ (long)Constants.cl<"c",46906>()) & (long)Constants.cl<"c",46907>();
      float var28 = var5 * (float)Constants.cf<"c",897>();

      float var10000;
      label17: {
         try {
            if (c<"S">(c<"Ø">(this, (long)Constants.cl<"c",46908>(), var2), var20, (long)Constants.cl<"c",46909>(), var2)) {
               var10000 = (float)Constants.cf<"c",898>();
               break label17;
            }
         } catch (2Q var32) {
            throw a(var32);
         }

         var10000 = (float)Constants.cf<"c",899>();
      }

      float var29 = var10000;
      double var10001 = c<"Ø">(this, (long)Constants.cl<"c",46910>(), var2);
      double var10002 = var29;
      double var10004 = (double)Constants.cd<"c",2650>();
      Object[] var10007 = new Object[]{null, null, null, null, (double)var28};
      var10007[3] = var10004;
      var10007[2] = var8;
      var10007[1] = var10002;
      var10007[0] = var10001;
      c<"R">(this, (float)c<"é">(var10007, (long)Constants.cl<"c",46911>(), var2), (long)Constants.cl<"c",46912>(), var2);
      var10001 = c<"Ø">(this, (long)Constants.cl<"c",46913>(), var2);
      double var10003 = (double)Constants.cd<"c",2651>();
      Object[] var10006 = new Object[]{null, null, null, (double)Constants.cd<"c",2652>()};
      var10006[2] = var10003;
      var10006[1] = var24;
      var10006[0] = var10001;
      c<"R">(this, (float)c<"é">(var10006, (long)Constants.cl<"c",46914>(), var2), (long)Constants.cl<"c",46915>(), var2);
      var10001 = c<"S">(this, new Object[]{var14}, (long)Constants.cl<"c",46916>(), var2);
      Object[] var10005 = new Object[]{null, null, (double)c<"S">(this, new Object[]{var26}, (long)Constants.cl<"c",46917>(), var2)};
      var10005[1] = var6;
      var10005[0] = var10001;
      double var30 = c<"S">(var4, var10005, (long)Constants.cl<"c",46918>(), var2);
      String var35 = c<"S">(this, new Object[]{var16}, (long)Constants.cl<"c",46919>(), var2);
      var10002 = c<"S">(this, new Object[]{var22}, (long)Constants.cl<"c",46920>(), var2)
         + a<"g">((int)Constants.ci<"c",5520>(), (long)Constants.cl<"c",46921>() ^ var2);
      var10007 = new Object[]{null, null, null, var10, c<"ç">((long)Constants.cl<"c",46922>(), var2)};
      var10007[2] = var30;
      var10007[1] = var10002;
      var10007[0] = var35;
      c<"S">(var4, var10007, (long)Constants.cl<"c",46923>(), var2);
      c<"S">(this, new Object[]{var18, var4}, (long)Constants.cl<"c",46924>(), var2);
      c<"S">(this, new Object[]{var12, var4}, (long)Constants.cl<"c",46925>(), var2);
   }

   private void _5/* $VF was: 25*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3h
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/8s.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46926 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46927 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46928 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46929 ]
      // 02e: land
      // 02f: dup2
      // 030: bipush 56
      // 032: lushr
      // 033: l2i
      // 034: istore 7
      // 036: dup2
      // 037: bipush 8
      // 039: lshl
      // 03a: bipush 32
      // 03c: lushr
      // 03d: l2i
      // 03e: istore 8
      // 040: dup2
      // 041: bipush 40
      // 043: lshl
      // 044: bipush 40
      // 046: lushr
      // 047: l2i
      // 048: istore 9
      // 04a: pop2
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46930 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46931 ]
      // 053: land
      // 054: dup2
      // 055: bipush 48
      // 057: lushr
      // 058: l2i
      // 059: istore 10
      // 05b: dup2
      // 05c: bipush 16
      // 05e: lshl
      // 05f: bipush 16
      // 061: lushr
      // 062: lstore 11
      // 064: pop2
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46932 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46933 ]
      // 06d: land
      // 06e: lstore 13
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46934 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46935 ]
      // 078: land
      // 079: lstore 15
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46936 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46937 ]
      // 083: land
      // 084: lstore 17
      // 086: dup2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46938 ]
      // 08a: lxor
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46939 ]
      // 08e: land
      // 08f: lstore 19
      // 091: dup2
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46940 ]
      // 095: lxor
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46941 ]
      // 099: land
      // 09a: lstore 21
      // 09c: dup2
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46942 ]
      // 0a0: lxor
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46943 ]
      // 0a4: land
      // 0a5: lstore 23
      // 0a7: pop2
      // 0a8: aload 0
      // 0a9: lload 15
      // 0ab: bipush 1
      // 0ac: anewarray 280
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46944 ]
      // 0bb: lload 2
      // 0bc: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5521 ]
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46945 ]
      // 0c7: lload 2
      // 0c8: lxor
      // 0c9: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: iadd
      // 0cf: istore 43
      // 0d1: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0d4: aload 0
      // 0d5: lload 23
      // 0d7: bipush 1
      // 0d8: anewarray 280
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46946 ]
      // 0e7: lload 2
      // 0e8: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 0
      // 0ee: lload 17
      // 0f0: bipush 1
      // 0f1: anewarray 280
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46947 ]
      // 100: lload 2
      // 101: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: iadd
      // 107: aload 0
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46948 ]
      // 10b: lload 2
      // 10c: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: iadd
      // 112: aload 0
      // 113: lload 19
      // 115: bipush 1
      // 116: anewarray 280
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46949 ]
      // 125: lload 2
      // 126: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: bipush 2
      // 12c: idiv
      // 12d: iadd
      // 12e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5522 ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46950 ]
      // 134: lload 2
      // 135: lxor
      // 136: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: isub
      // 13c: istore 44
      // 13e: astore 42
      // 140: aload 4
      // 142: aload 0
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46951 ]
      // 146: lload 2
      // 147: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: lload 5
      // 14e: dup2_x1
      // 14f: pop2
      // 150: iload 43
      // 152: i2d
      // 153: iload 44
      // 155: i2d
      // 156: iload 43
      // 158: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5523 ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46952 ]
      // 15e: lload 2
      // 15f: lxor
      // 160: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: iadd
      // 166: i2d
      // 167: iload 44
      // 169: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5524 ]
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46953 ]
      // 16f: lload 2
      // 170: lxor
      // 171: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: iadd
      // 177: i2d
      // 178: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2653 ]
      // 17b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2654 ]
      // 17e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2655 ]
      // 181: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2656 ]
      // 184: bipush 10
      // 186: anewarray 280
      // 189: dup_x2
      // 18a: dup_x2
      // 18b: pop
      // 18c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18f: bipush 9
      // 191: swap
      // 192: aastore
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 199: bipush 8
      // 19b: swap
      // 19c: aastore
      // 19d: dup_x2
      // 19e: dup_x2
      // 19f: pop
      // 1a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a3: bipush 7
      // 1a5: swap
      // 1a6: aastore
      // 1a7: dup_x2
      // 1a8: dup_x2
      // 1a9: pop
      // 1aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ad: bipush 6
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x2
      // 1b2: dup_x2
      // 1b3: pop
      // 1b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b7: bipush 5
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c0: bipush 4
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c9: bipush 3
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d2: bipush 2
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: bipush 1
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x2
      // 1db: dup_x2
      // 1dc: pop
      // 1dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e0: bipush 0
      // 1e1: swap
      // 1e2: aastore
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46954 ]
      // 1e6: lload 2
      // 1e7: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: aload 4
      // 1ee: aload 0
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46955 ]
      // 1f2: lload 2
      // 1f3: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: lload 5
      // 1fa: dup2_x1
      // 1fb: pop2
      // 1fc: iload 43
      // 1fe: bipush 1
      // 1ff: iadd
      // 200: i2d
      // 201: iload 44
      // 203: bipush 1
      // 204: iadd
      // 205: i2d
      // 206: iload 43
      // 208: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5525 ]
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46956 ]
      // 20e: lload 2
      // 20f: lxor
      // 210: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: iadd
      // 216: bipush 1
      // 217: isub
      // 218: i2d
      // 219: iload 44
      // 21b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5526 ]
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46957 ]
      // 221: lload 2
      // 222: lxor
      // 223: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: iadd
      // 229: bipush 1
      // 22a: isub
      // 22b: i2d
      // 22c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2657 ]
      // 22f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2658 ]
      // 232: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2659 ]
      // 235: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2660 ]
      // 238: bipush 10
      // 23a: anewarray 280
      // 23d: dup_x2
      // 23e: dup_x2
      // 23f: pop
      // 240: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 243: bipush 9
      // 245: swap
      // 246: aastore
      // 247: dup_x2
      // 248: dup_x2
      // 249: pop
      // 24a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24d: bipush 8
      // 24f: swap
      // 250: aastore
      // 251: dup_x2
      // 252: dup_x2
      // 253: pop
      // 254: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 257: bipush 7
      // 259: swap
      // 25a: aastore
      // 25b: dup_x2
      // 25c: dup_x2
      // 25d: pop
      // 25e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 261: bipush 6
      // 263: swap
      // 264: aastore
      // 265: dup_x2
      // 266: dup_x2
      // 267: pop
      // 268: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26b: bipush 5
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x2
      // 26f: dup_x2
      // 270: pop
      // 271: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 274: bipush 4
      // 275: swap
      // 276: aastore
      // 277: dup_x2
      // 278: dup_x2
      // 279: pop
      // 27a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27d: bipush 3
      // 27e: swap
      // 27f: aastore
      // 280: dup_x2
      // 281: dup_x2
      // 282: pop
      // 283: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 286: bipush 2
      // 287: swap
      // 288: aastore
      // 289: dup_x1
      // 28a: swap
      // 28b: bipush 1
      // 28c: swap
      // 28d: aastore
      // 28e: dup_x2
      // 28f: dup_x2
      // 290: pop
      // 291: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 294: bipush 0
      // 295: swap
      // 296: aastore
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46958 ]
      // 29a: lload 2
      // 29b: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: aload 0
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46959 ]
      // 2a4: lload 2
      // 2a5: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 900 ]
      // 2ad: fcmpl
      // 2ae: ifle 5ca
      // 2b1: new dev/krypton/2l
      // 2b4: dup
      // 2b5: aload 0
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46960 ]
      // 2b9: lload 2
      // 2ba: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: iload 10
      // 2c1: i2s
      // 2c2: lload 11
      // 2c4: bipush 2
      // 2c5: anewarray 280
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 1
      // 2cf: swap
      // 2d0: aastore
      // 2d1: dup_x1
      // 2d2: swap
      // 2d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d6: bipush 0
      // 2d7: swap
      // 2d8: aastore
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46961 ]
      // 2dc: lload 2
      // 2dd: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: aload 0
      // 2e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46962 ]
      // 2e6: lload 2
      // 2e7: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: iload 7
      // 2ee: i2b
      // 2ef: iload 8
      // 2f1: iload 9
      // 2f3: bipush 3
      // 2f4: anewarray 280
      // 2f7: dup_x1
      // 2f8: swap
      // 2f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fc: bipush 2
      // 2fd: swap
      // 2fe: aastore
      // 2ff: dup_x1
      // 300: swap
      // 301: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 304: bipush 1
      // 305: swap
      // 306: aastore
      // 307: dup_x1
      // 308: swap
      // 309: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30c: bipush 0
      // 30d: swap
      // 30e: aastore
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46963 ]
      // 312: lload 2
      // 313: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: aload 0
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46964 ]
      // 31c: lload 2
      // 31d: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: lload 13
      // 324: bipush 1
      // 325: anewarray 280
      // 328: dup_x2
      // 329: dup_x2
      // 32a: pop
      // 32b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32e: bipush 0
      // 32f: swap
      // 330: aastore
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46965 ]
      // 334: lload 2
      // 335: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 901 ]
      // 33d: aload 0
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46966 ]
      // 341: lload 2
      // 342: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: fmul
      // 348: f2i
      // 349: lload 21
      // 34b: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 34e: astore 45
      // 350: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 902 ]
      // 353: fstore 46
      // 355: iload 43
      // 357: bipush 2
      // 358: iadd
      // 359: i2f
      // 35a: fload 46
      // 35c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 903 ]
      // 35f: aload 0
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46967 ]
      // 363: lload 2
      // 364: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: fsub
      // 36a: fmul
      // 36b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 904 ]
      // 36e: fdiv
      // 36f: fadd
      // 370: fstore 47
      // 372: iload 44
      // 374: bipush 2
      // 375: iadd
      // 376: i2f
      // 377: fload 46
      // 379: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 905 ]
      // 37c: aload 0
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46968 ]
      // 380: lload 2
      // 381: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: fsub
      // 387: fmul
      // 388: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 906 ]
      // 38b: fdiv
      // 38c: fadd
      // 38d: fstore 48
      // 38f: aload 4
      // 391: lload 5
      // 393: aload 45
      // 395: fload 47
      // 397: f2d
      // 398: fload 48
      // 39a: f2d
      // 39b: fload 47
      // 39d: fload 46
      // 39f: aload 0
      // 3a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46969 ]
      // 3a3: lload 2
      // 3a4: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: fmul
      // 3aa: fadd
      // 3ab: f2d
      // 3ac: fload 48
      // 3ae: fload 46
      // 3b0: aload 0
      // 3b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46970 ]
      // 3b4: lload 2
      // 3b5: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: fmul
      // 3bb: fadd
      // 3bc: f2d
      // 3bd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2661 ]
      // 3c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2662 ]
      // 3c3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2663 ]
      // 3c6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2664 ]
      // 3c9: bipush 10
      // 3cb: anewarray 280
      // 3ce: dup_x2
      // 3cf: dup_x2
      // 3d0: pop
      // 3d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d4: bipush 9
      // 3d6: swap
      // 3d7: aastore
      // 3d8: dup_x2
      // 3d9: dup_x2
      // 3da: pop
      // 3db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3de: bipush 8
      // 3e0: swap
      // 3e1: aastore
      // 3e2: dup_x2
      // 3e3: dup_x2
      // 3e4: pop
      // 3e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e8: bipush 7
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x2
      // 3ed: dup_x2
      // 3ee: pop
      // 3ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f2: bipush 6
      // 3f4: swap
      // 3f5: aastore
      // 3f6: dup_x2
      // 3f7: dup_x2
      // 3f8: pop
      // 3f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3fc: bipush 5
      // 3fd: swap
      // 3fe: aastore
      // 3ff: dup_x2
      // 400: dup_x2
      // 401: pop
      // 402: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 405: bipush 4
      // 406: swap
      // 407: aastore
      // 408: dup_x2
      // 409: dup_x2
      // 40a: pop
      // 40b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40e: bipush 3
      // 40f: swap
      // 410: aastore
      // 411: dup_x2
      // 412: dup_x2
      // 413: pop
      // 414: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 417: bipush 2
      // 418: swap
      // 419: aastore
      // 41a: dup_x1
      // 41b: swap
      // 41c: bipush 1
      // 41d: swap
      // 41e: aastore
      // 41f: dup_x2
      // 420: dup_x2
      // 421: pop
      // 422: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 425: bipush 0
      // 426: swap
      // 427: aastore
      // 428: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46971 ]
      // 42b: lload 2
      // 42c: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: aload 0
      // 432: aload 42
      // 434: ifnull 456
      // 437: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46972 ]
      // 43a: lload 2
      // 43b: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 907 ]
      // 443: fcmpl
      // 444: ifle 5ca
      // 447: goto 44e
      // 44a: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44d: athrow
      // 44e: aload 0
      // 44f: goto 456
      // 452: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 455: athrow
      // 456: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46973 ]
      // 459: lload 2
      // 45a: invokedynamic Ø (Ljava/lang/Object;JJ)F bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 908 ]
      // 462: fsub
      // 463: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 909 ]
      // 466: fmul
      // 467: fstore 49
      // 469: aload 4
      // 46b: new dev/krypton/2l
      // 46e: dup
      // 46f: aload 0
      // 470: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46974 ]
      // 473: lload 2
      // 474: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: iload 10
      // 47b: i2s
      // 47c: lload 11
      // 47e: bipush 2
      // 47f: anewarray 280
      // 482: dup_x2
      // 483: dup_x2
      // 484: pop
      // 485: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 488: bipush 1
      // 489: swap
      // 48a: aastore
      // 48b: dup_x1
      // 48c: swap
      // 48d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 490: bipush 0
      // 491: swap
      // 492: aastore
      // 493: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46975 ]
      // 496: lload 2
      // 497: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: aload 0
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46976 ]
      // 4a0: lload 2
      // 4a1: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: iload 7
      // 4a8: i2b
      // 4a9: iload 8
      // 4ab: iload 9
      // 4ad: bipush 3
      // 4ae: anewarray 280
      // 4b1: dup_x1
      // 4b2: swap
      // 4b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b6: bipush 2
      // 4b7: swap
      // 4b8: aastore
      // 4b9: dup_x1
      // 4ba: swap
      // 4bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4be: bipush 1
      // 4bf: swap
      // 4c0: aastore
      // 4c1: dup_x1
      // 4c2: swap
      // 4c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4c6: bipush 0
      // 4c7: swap
      // 4c8: aastore
      // 4c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46977 ]
      // 4cc: lload 2
      // 4cd: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: aload 0
      // 4d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46978 ]
      // 4d6: lload 2
      // 4d7: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: lload 13
      // 4de: bipush 1
      // 4df: anewarray 280
      // 4e2: dup_x2
      // 4e3: dup_x2
      // 4e4: pop
      // 4e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e8: bipush 0
      // 4e9: swap
      // 4ea: aastore
      // 4eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46979 ]
      // 4ee: lload 2
      // 4ef: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 910 ]
      // 4f7: fload 49
      // 4f9: fmul
      // 4fa: f2i
      // 4fb: lload 21
      // 4fd: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 500: iload 43
      // 502: bipush 1
      // 503: isub
      // 504: i2d
      // 505: iload 44
      // 507: bipush 1
      // 508: isub
      // 509: i2d
      // 50a: iload 43
      // 50c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5527 ]
      // 50f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46980 ]
      // 512: lload 2
      // 513: lxor
      // 514: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: iadd
      // 51a: bipush 1
      // 51b: iadd
      // 51c: i2d
      // 51d: iload 44
      // 51f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5528 ]
      // 522: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46981 ]
      // 525: lload 2
      // 526: lxor
      // 527: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52c: iadd
      // 52d: bipush 1
      // 52e: iadd
      // 52f: i2d
      // 530: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2665 ]
      // 533: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2666 ]
      // 536: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2667 ]
      // 539: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2668 ]
      // 53c: dstore 25
      // 53e: dstore 27
      // 540: dstore 29
      // 542: dstore 31
      // 544: dstore 33
      // 546: dstore 35
      // 548: dstore 37
      // 54a: dstore 39
      // 54c: astore 41
      // 54e: lload 5
      // 550: aload 41
      // 552: dload 39
      // 554: dload 37
      // 556: dload 35
      // 558: dload 33
      // 55a: dload 31
      // 55c: dload 29
      // 55e: dload 27
      // 560: dload 25
      // 562: bipush 10
      // 564: anewarray 280
      // 567: dup_x2
      // 568: dup_x2
      // 569: pop
      // 56a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 56d: bipush 9
      // 56f: swap
      // 570: aastore
      // 571: dup_x2
      // 572: dup_x2
      // 573: pop
      // 574: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 577: bipush 8
      // 579: swap
      // 57a: aastore
      // 57b: dup_x2
      // 57c: dup_x2
      // 57d: pop
      // 57e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 581: bipush 7
      // 583: swap
      // 584: aastore
      // 585: dup_x2
      // 586: dup_x2
      // 587: pop
      // 588: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 58b: bipush 6
      // 58d: swap
      // 58e: aastore
      // 58f: dup_x2
      // 590: dup_x2
      // 591: pop
      // 592: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 595: bipush 5
      // 596: swap
      // 597: aastore
      // 598: dup_x2
      // 599: dup_x2
      // 59a: pop
      // 59b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 59e: bipush 4
      // 59f: swap
      // 5a0: aastore
      // 5a1: dup_x2
      // 5a2: dup_x2
      // 5a3: pop
      // 5a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5a7: bipush 3
      // 5a8: swap
      // 5a9: aastore
      // 5aa: dup_x2
      // 5ab: dup_x2
      // 5ac: pop
      // 5ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b0: bipush 2
      // 5b1: swap
      // 5b2: aastore
      // 5b3: dup_x1
      // 5b4: swap
      // 5b5: bipush 1
      // 5b6: swap
      // 5b7: aastore
      // 5b8: dup_x2
      // 5b9: dup_x2
      // 5ba: pop
      // 5bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5be: bipush 0
      // 5bf: swap
      // 5c0: aastore
      // 5c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46982 ]
      // 5c4: lload 2
      // 5c5: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: return
   }

   private void _f/* $VF was: 2f*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3h
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/8s.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46983 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46984 ]
      // 022: land
      // 023: dup2
      // 024: bipush 48
      // 026: lushr
      // 027: l2i
      // 028: istore 5
      // 02a: dup2
      // 02b: bipush 16
      // 02d: lshl
      // 02e: bipush 16
      // 030: lushr
      // 031: lstore 6
      // 033: pop2
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46985 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46986 ]
      // 03c: land
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46987 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46988 ]
      // 047: land
      // 048: lstore 10
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46989 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46990 ]
      // 052: land
      // 053: lstore 12
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46991 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46992 ]
      // 05d: land
      // 05e: lstore 14
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46993 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46994 ]
      // 068: land
      // 069: lstore 16
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46995 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46996 ]
      // 073: land
      // 074: lstore 18
      // 076: dup2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46997 ]
      // 07a: lxor
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46998 ]
      // 07e: land
      // 07f: lstore 20
      // 081: dup2
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46999 ]
      // 085: lxor
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47000 ]
      // 089: land
      // 08a: lstore 22
      // 08c: dup2
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47001 ]
      // 090: lxor
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47002 ]
      // 094: land
      // 095: lstore 24
      // 097: dup2
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47003 ]
      // 09b: lxor
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47004 ]
      // 09f: land
      // 0a0: lstore 26
      // 0a2: dup2
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47005 ]
      // 0a6: lxor
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47006 ]
      // 0aa: land
      // 0ab: lstore 28
      // 0ad: dup2
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47007 ]
      // 0b1: lxor
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47008 ]
      // 0b5: land
      // 0b6: lstore 30
      // 0b8: pop2
      // 0b9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5529 ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47009 ]
      // 0bf: lload 3
      // 0c0: lxor
      // 0c1: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: istore 33
      // 0c8: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0cb: aload 0
      // 0cc: lload 16
      // 0ce: bipush 1
      // 0cf: anewarray 280
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47010 ]
      // 0de: lload 3
      // 0df: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: aload 0
      // 0e5: lload 22
      // 0e7: bipush 1
      // 0e8: anewarray 280
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47011 ]
      // 0f7: lload 3
      // 0f8: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: iadd
      // 0fe: iload 33
      // 100: isub
      // 101: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5530 ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47012 ]
      // 107: lload 3
      // 108: lxor
      // 109: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: isub
      // 10f: istore 34
      // 111: aload 0
      // 112: lload 20
      // 114: bipush 1
      // 115: anewarray 280
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47013 ]
      // 124: lload 3
      // 125: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: aload 0
      // 12b: lload 26
      // 12d: bipush 1
      // 12e: anewarray 280
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47014 ]
      // 13d: lload 3
      // 13e: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: iadd
      // 144: aload 0
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47015 ]
      // 148: lload 3
      // 149: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: iadd
      // 14f: aload 0
      // 150: lload 28
      // 152: bipush 1
      // 153: anewarray 280
      // 156: dup_x2
      // 157: dup_x2
      // 158: pop
      // 159: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15c: bipush 0
      // 15d: swap
      // 15e: aastore
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47016 ]
      // 162: lload 3
      // 163: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: bipush 2
      // 169: idiv
      // 16a: iadd
      // 16b: istore 35
      // 16d: iload 35
      // 16f: iload 33
      // 171: bipush 2
      // 172: idiv
      // 173: isub
      // 174: istore 36
      // 176: astore 32
      // 178: aload 2
      // 179: aload 0
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47017 ]
      // 17d: lload 3
      // 17e: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: iload 34
      // 185: i2d
      // 186: iload 36
      // 188: i2d
      // 189: lload 24
      // 18b: dup2_x2
      // 18c: pop2
      // 18d: iload 34
      // 18f: iload 33
      // 191: iadd
      // 192: i2d
      // 193: iload 36
      // 195: iload 33
      // 197: iadd
      // 198: i2d
      // 199: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2669 ]
      // 19c: bipush 7
      // 19e: anewarray 280
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a7: bipush 6
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b1: bipush 5
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ba: bipush 4
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c3: bipush 3
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 2
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47018 ]
      // 1e0: lload 3
      // 1e1: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: aload 0
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47019 ]
      // 1ea: lload 3
      // 1eb: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: lload 14
      // 1f2: bipush 1
      // 1f3: anewarray 280
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fc: bipush 0
      // 1fd: swap
      // 1fe: aastore
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47020 ]
      // 202: lload 3
      // 203: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: astore 37
      // 20a: aload 37
      // 20c: aload 32
      // 20e: ifnull 21d
      // 211: ifnull 2a0
      // 214: goto 21b
      // 217: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21a: athrow
      // 21b: aload 37
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47021 ]
      // 220: lload 3
      // 221: invokedynamic ç (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: if_acmpeq 2a0
      // 229: aload 2
      // 22a: lload 18
      // 22c: bipush 1
      // 22d: anewarray 280
      // 230: dup_x2
      // 231: dup_x2
      // 232: pop
      // 233: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 236: bipush 0
      // 237: swap
      // 238: aastore
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47022 ]
      // 23c: lload 3
      // 23d: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: new net/minecraft/class_1799
      // 245: dup
      // 246: aload 37
      // 248: invokespecial net/minecraft/class_1799.<init> (Lnet/minecraft/class_1935;)V
      // 24b: iload 34
      // 24d: bipush 3
      // 24e: iadd
      // 24f: iload 36
      // 251: bipush 3
      // 252: iadd
      // 253: iload 5
      // 255: i2c
      // 256: swap
      // 257: lload 6
      // 259: dup2_x1
      // 25a: pop2
      // 25b: bipush 6
      // 25d: anewarray 280
      // 260: dup_x1
      // 261: swap
      // 262: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 265: bipush 5
      // 266: swap
      // 267: aastore
      // 268: dup_x2
      // 269: dup_x2
      // 26a: pop
      // 26b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26e: bipush 4
      // 26f: swap
      // 270: aastore
      // 271: dup_x1
      // 272: swap
      // 273: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 276: bipush 3
      // 277: swap
      // 278: aastore
      // 279: dup_x1
      // 27a: swap
      // 27b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27e: bipush 2
      // 27f: swap
      // 280: aastore
      // 281: dup_x1
      // 282: swap
      // 283: bipush 1
      // 284: swap
      // 285: aastore
      // 286: dup_x1
      // 287: swap
      // 288: bipush 0
      // 289: swap
      // 28a: aastore
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47023 ]
      // 28e: lload 3
      // 28f: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: aload 32
      // 296: ifnonnull 37f
      // 299: goto 2a0
      // 29c: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29f: athrow
      // 2a0: aload 2
      // 2a1: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 28722 ]
      // 2a4: iload 34
      // 2a6: i2d
      // 2a7: iload 33
      // 2a9: i2d
      // 2aa: aload 2
      // 2ab: lload 12
      // 2ad: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 28723 ]
      // 2b0: bipush 2
      // 2b1: anewarray 280
      // 2b4: dup_x1
      // 2b5: swap
      // 2b6: bipush 1
      // 2b7: swap
      // 2b8: aastore
      // 2b9: dup_x2
      // 2ba: dup_x2
      // 2bb: pop
      // 2bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bf: bipush 0
      // 2c0: swap
      // 2c1: aastore
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47024 ]
      // 2c5: lload 3
      // 2c6: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: dsub
      // 2cc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2670 ]
      // 2cf: ddiv
      // 2d0: dadd
      // 2d1: aload 2
      // 2d2: iload 36
      // 2d4: i2d
      // 2d5: iload 33
      // 2d7: i2d
      // 2d8: lload 8
      // 2da: dup2_x2
      // 2db: pop2
      // 2dc: bipush 3
      // 2dd: anewarray 280
      // 2e0: dup_x2
      // 2e1: dup_x2
      // 2e2: pop
      // 2e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e6: bipush 2
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x2
      // 2ea: dup_x2
      // 2eb: pop
      // 2ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ef: bipush 1
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f8: bipush 0
      // 2f9: swap
      // 2fa: aastore
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47025 ]
      // 2fe: lload 3
      // 2ff: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: new dev/krypton/2l
      // 307: dup
      // 308: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5531 ]
      // 30b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47026 ]
      // 30e: lload 3
      // 30f: lxor
      // 310: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5532 ]
      // 318: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47027 ]
      // 31b: lload 3
      // 31c: lxor
      // 31d: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5533 ]
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47028 ]
      // 328: lload 3
      // 329: lxor
      // 32a: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5534 ]
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47029 ]
      // 335: lload 3
      // 336: lxor
      // 337: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: lload 30
      // 33e: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 341: lload 10
      // 343: dup2_x1
      // 344: pop2
      // 345: bipush 5
      // 346: anewarray 280
      // 349: dup_x1
      // 34a: swap
      // 34b: bipush 4
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 354: bipush 3
      // 355: swap
      // 356: aastore
      // 357: dup_x2
      // 358: dup_x2
      // 359: pop
      // 35a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35d: bipush 2
      // 35e: swap
      // 35f: aastore
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 366: bipush 1
      // 367: swap
      // 368: aastore
      // 369: dup_x1
      // 36a: swap
      // 36b: bipush 0
      // 36c: swap
      // 36d: aastore
      // 36e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47030 ]
      // 371: lload 3
      // 372: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: pop2
      // 378: goto 37f
      // 37b: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37e: athrow
      // 37f: return
   }

   private boolean _/* $VF was: 3*/(Object[] param1) {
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
      // 00a: istore 8
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 2
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 6
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 4
      // 02c: pop
      // 02d: iload 8
      // 02f: i2l
      // 030: bipush 48
      // 032: lshl
      // 033: lload 4
      // 035: bipush 16
      // 037: lshl
      // 038: bipush 16
      // 03a: lushr
      // 03b: lor
      // 03c: getstatic dev/krypton/8s.a J
      // 03f: lxor
      // 040: lstore 9
      // 042: lload 9
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47031 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47032 ]
      // 04c: land
      // 04d: lstore 11
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47033 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47034 ]
      // 057: land
      // 058: lstore 13
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47035 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47036 ]
      // 062: land
      // 063: lstore 15
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47037 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47038 ]
      // 06d: land
      // 06e: lstore 17
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47039 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47040 ]
      // 078: land
      // 079: lstore 19
      // 07b: pop2
      // 07c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5535 ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47041 ]
      // 082: lload 9
      // 084: lxor
      // 085: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: istore 22
      // 08c: aload 0
      // 08d: lload 13
      // 08f: bipush 1
      // 090: anewarray 280
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 0
      // 09a: swap
      // 09b: aastore
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47042 ]
      // 09f: lload 9
      // 0a1: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 0
      // 0a7: lload 11
      // 0a9: bipush 1
      // 0aa: anewarray 280
      // 0ad: dup_x2
      // 0ae: dup_x2
      // 0af: pop
      // 0b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b3: bipush 0
      // 0b4: swap
      // 0b5: aastore
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47043 ]
      // 0b9: lload 9
      // 0bb: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: iadd
      // 0c1: iload 22
      // 0c3: isub
      // 0c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5536 ]
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47044 ]
      // 0ca: lload 9
      // 0cc: lxor
      // 0cd: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: isub
      // 0d3: istore 23
      // 0d5: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0d8: aload 0
      // 0d9: lload 19
      // 0db: bipush 1
      // 0dc: anewarray 280
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47045 ]
      // 0eb: lload 9
      // 0ed: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aload 0
      // 0f3: lload 15
      // 0f5: bipush 1
      // 0f6: anewarray 280
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47046 ]
      // 105: lload 9
      // 107: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: iadd
      // 10d: aload 0
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47047 ]
      // 111: lload 9
      // 113: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: iadd
      // 119: aload 0
      // 11a: lload 17
      // 11c: bipush 1
      // 11d: anewarray 280
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47048 ]
      // 12c: lload 9
      // 12e: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: bipush 2
      // 134: idiv
      // 135: iadd
      // 136: istore 24
      // 138: astore 21
      // 13a: iload 24
      // 13c: iload 22
      // 13e: bipush 2
      // 13f: idiv
      // 140: isub
      // 141: istore 25
      // 143: dload 2
      // 144: iload 23
      // 146: i2d
      // 147: aload 21
      // 149: ifnull 176
      // 14c: dcmpl
      // 14d: iflt 1be
      // 150: goto 157
      // 153: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 156: athrow
      // 157: dload 2
      // 158: iload 8
      // 15a: iflt 183
      // 15d: aload 21
      // 15f: ifnull 183
      // 162: goto 169
      // 165: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: iload 23
      // 16b: iload 22
      // 16d: iadd
      // 16e: i2d
      // 16f: goto 176
      // 172: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 175: athrow
      // 176: dcmpg
      // 177: ifgt 1be
      // 17a: dload 6
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 182: athrow
      // 183: iload 25
      // 185: iload 8
      // 187: iflt 1a9
      // 18a: aload 21
      // 18c: ifnull 1a9
      // 18f: i2d
      // 190: dcmpl
      // 191: iflt 1be
      // 194: goto 19b
      // 197: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19a: athrow
      // 19b: dload 6
      // 19d: iload 25
      // 19f: iload 22
      // 1a1: iadd
      // 1a2: goto 1a9
      // 1a5: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a8: athrow
      // 1a9: i2d
      // 1aa: dcmpg
      // 1ab: aload 21
      // 1ad: ifnull 1bb
      // 1b0: ifgt 1be
      // 1b3: goto 1ba
      // 1b6: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b9: athrow
      // 1ba: bipush 1
      // 1bb: goto 1bf
      // 1be: bipush 0
      // 1bf: ireturn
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_11908
      // 011: astore 2
      // 012: pop
      // 013: lload 3
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47049 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47050 ]
      // 01c: land
      // 01d: lstore 5
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47051 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47052 ]
      // 027: land
      // 028: lstore 7
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47053 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47054 ]
      // 032: land
      // 033: lstore 9
      // 035: pop2
      // 036: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 039: astore 11
      // 03b: aload 0
      // 03c: aload 11
      // 03e: ifnull 0fc
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47055 ]
      // 044: lload 3
      // 045: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifeq 0fb
      // 04d: goto 054
      // 050: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 053: athrow
      // 054: aload 0
      // 055: aload 11
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47056 ]
      // 05a: lload 3
      // 05b: lcmp
      // 05c: ifle 111
      // 05f: ifnull 0fc
      // 062: goto 069
      // 065: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 068: athrow
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47057 ]
      // 06c: lload 3
      // 06d: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/5M; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47058 ]
      // 075: lload 3
      // 076: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ifeq 0fb
      // 07e: goto 085
      // 081: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: aload 2
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47059 ]
      // 089: lload 3
      // 08a: invokedynamic S (Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5537 ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47060 ]
      // 095: lload 3
      // 096: lxor
      // 097: invokedynamic g (IJ)I bsm=dev/krypton/8s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: if_icmpne 0fb
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47061 ]
      // 0aa: lload 3
      // 0ab: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 0
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47062 ]
      // 0b4: lload 3
      // 0b5: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: lload 9
      // 0bc: bipush 1
      // 0bd: anewarray 280
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47063 ]
      // 0cc: lload 3
      // 0cd: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 5
      // 0d4: dup2_x1
      // 0d5: pop2
      // 0d6: bipush 2
      // 0d7: anewarray 280
      // 0da: dup_x1
      // 0db: swap
      // 0dc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0df: bipush 1
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47064 ]
      // 0ee: lload 3
      // 0ef: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: lload 7
      // 0fe: aload 2
      // 0ff: bipush 2
      // 100: anewarray 280
      // 103: dup_x1
      // 104: swap
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: invokespecial dev/krypton/0L.6L ([Ljava/lang/Object;)V
      // 114: return
   }

   @Override
   public void _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_11909
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: lload 3
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47065 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47066 ]
      // 027: land
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47067 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47068 ]
      // 032: land
      // 033: dup2
      // 034: bipush 48
      // 036: lushr
      // 037: l2i
      // 038: istore 8
      // 03a: dup2
      // 03b: bipush 16
      // 03d: lshl
      // 03e: bipush 16
      // 040: lushr
      // 041: lstore 9
      // 043: pop2
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47069 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47070 ]
      // 04c: land
      // 04d: lstore 11
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47071 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47072 ]
      // 057: land
      // 058: lstore 13
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47073 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47074 ]
      // 062: land
      // 063: lstore 15
      // 065: pop2
      // 066: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 069: astore 17
      // 06b: aload 0
      // 06c: aload 17
      // 06e: ifnull 1b6
      // 071: aload 2
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47075 ]
      // 075: lload 3
      // 076: invokedynamic S (Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: lload 6
      // 07d: dup2_x2
      // 07e: pop2
      // 07f: aload 2
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47076 ]
      // 083: lload 3
      // 084: invokedynamic S (Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: bipush 3
      // 08a: anewarray 280
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 093: bipush 2
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09c: bipush 1
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47077 ]
      // 0ab: lload 3
      // 0ac: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ifeq 1b5
      // 0b4: goto 0bb
      // 0b7: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ba: athrow
      // 0bb: aload 2
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47078 ]
      // 0bf: lload 3
      // 0c0: invokedynamic S (Ljava/lang/Object;JJ)I bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: lload 3
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47079 ]
      // 0c9: lcmp
      // 0ca: ifgt 144
      // 0cd: aload 17
      // 0cf: ifnull 144
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d8: athrow
      // 0d9: ifne 1b5
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: aload 17
      // 0e6: ifnull 194
      // 0e9: goto 0f0
      // 0ec: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: aload 2
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47080 ]
      // 0f4: lload 3
      // 0f5: invokedynamic S (Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 2
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47081 ]
      // 0fe: lload 3
      // 0ff: invokedynamic S (Ljava/lang/Object;JJ)D bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: iload 8
      // 106: i2c
      // 107: dup_x2
      // 108: pop
      // 109: lload 9
      // 10b: dup2_x2
      // 10c: pop2
      // 10d: bipush 4
      // 10e: anewarray 280
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 117: bipush 3
      // 118: swap
      // 119: aastore
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 120: bipush 2
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 128: bipush 1
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47082 ]
      // 137: lload 3
      // 138: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: goto 144
      // 140: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 143: athrow
      // 144: ifeq 18c
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47083 ]
      // 14a: lload 3
      // 14b: invokedynamic ç (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 0
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47084 ]
      // 154: lload 3
      // 155: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: lload 15
      // 15c: bipush 2
      // 15d: anewarray 280
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47085 ]
      // 171: lload 3
      // 172: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47086 ]
      // 17a: lload 3
      // 17b: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: aload 17
      // 182: ifnonnull 1b5
      // 185: goto 18c
      // 188: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: aload 0
      // 18d: goto 194
      // 190: invokestatic dev/krypton/8s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 193: athrow
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47087 ]
      // 197: lload 3
      // 198: invokedynamic Ø (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: lload 13
      // 19f: bipush 1
      // 1a0: anewarray 280
      // 1a3: dup_x2
      // 1a4: dup_x2
      // 1a5: pop
      // 1a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a9: bipush 0
      // 1aa: swap
      // 1ab: aastore
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47088 ]
      // 1af: lload 3
      // 1b0: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8s.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: aload 0
      // 1b6: lload 11
      // 1b8: aload 2
      // 1b9: iload 5
      // 1bb: bipush 3
      // 1bc: anewarray 280
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1c4: bipush 2
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: bipush 1
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d2: bipush 0
      // 1d3: swap
      // 1d4: aastore
      // 1d5: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 1d8: return
   }

   @Override
   public void _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",47089>()) & (long)Constants.cl<"c",47090>();
      long var6 = (var2 ^ (long)Constants.cl<"c",47091>()) & (long)Constants.cl<"c",47092>();

      8s var10000;
      float var10001;
      label17: {
         try {
            super.8(new Object[]{var6});
            var10000 = this;
            if (c<"S">(c<"Ø">(this, (long)Constants.cl<"c",47093>(), var2), var4, (long)Constants.cl<"c",47094>(), var2)) {
               var10001 = (float)Constants.cf<"c",911>();
               break label17;
            }
         } catch (2Q var8) {
            throw a(var8);
         }

         var10001 = (float)Constants.cf<"c",912>();
      }

      c<"R">(var10000, var10001, (long)Constants.cl<"c",47095>(), var2);
   }

   static {
      b();
      long var0 = a ^ 83690505631483L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[21];
      int var5 = 0;
      String var6 = "\u009at ÔJ\u001e\u009a¶cT\u00ad\u008a4UÛ,\u008a\u001b²>.¼+÷û}k7¨Ì\u009e$d\u008eÆ\u0016\u008d\u000fÈ!\u008f\u0089I\u009d\u001ab¼Íc3¬Elëîù\u0081;ß\u001bc\u009cÉ¾kËHK\u0007Xpö\u001er\u008a§!ÖÐ½J\tp\u0087eí\u009f\u009fìøÃ»Xñ¿×QÄUO±\u0099«%yA=È~£kÔ2¿\u0084\fº\"\u009fN!ËL\u0006äýf\u0088@4\u001dÓÆBÖRs\u0092\u008fJêµ,\"\u0088Ñ\u0090\u001e¬Æpæ";
      int var7 = "\u009at ÔJ\u001e\u009a¶cT\u00ad\u008a4UÛ,\u008a\u001b²>.¼+÷û}k7¨Ì\u009e$d\u008eÆ\u0016\u008d\u000fÈ!\u008f\u0089I\u009d\u001ab¼Íc3¬Elëîù\u0081;ß\u001bc\u009cÉ¾kËHK\u0007Xpö\u001er\u008a§!ÖÐ½J\tp\u0087eí\u009f\u009fìøÃ»Xñ¿×QÄUO±\u0099«%yA=È~£kÔ2¿\u0084\fº\"\u009fN!ËL\u0006äýf\u0088@4\u001dÓÆBÖRs\u0092\u008fJêµ,\"\u0088Ñ\u0090\u001e¬Æpæ"
         .length();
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
                     d = var8;
                     e = new Integer[21];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0019}+¨U\u0099\r\u0013:f\u0093\bôB\u0004ü";
                  var7 = "\u0019}+¨U\u0099\r\u0013:f\u0093\bôB\u0004ü".length();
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

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",47096>()) ^ (int)Constants.ci<"c",5538>();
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28724>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28725>()),
                  new IvParameterSpec(new byte[8])
               };
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",28726>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5539>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5540>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5541>()) << 8
            | var10[7] & (int)Constants.ci<"c",5542>();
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
            (String)Constants.cs<"c",28727>() + (String)Constants.cs<"c",28728>() + var1 + (String)Constants.cs<"c",28729>() + var2.toString(), var5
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
               case 0 -> 53;
               case 1 -> 61;
               case 2 -> 14;
               case 3 -> 37;
               case 4 -> 46;
               case 5 -> 13;
               case 6 -> 25;
               case 7 -> 54;
               case 8 -> 18;
               case 9 -> 20;
               case 10 -> 48;
               case 11 -> 17;
               case 12 -> 50;
               case 13 -> 2;
               case 14 -> 33;
               case 15 -> 42;
               case 16 -> 57;
               case 17 -> 51;
               case 18 -> 47;
               case 19 -> 32;
               case 20 -> 19;
               case 21 -> 56;
               case 22 -> 8;
               case 23 -> 3;
               case 24 -> 12;
               case 25 -> 4;
               case 26 -> 9;
               case 27 -> 60;
               case 28 -> 28;
               case 29 -> 10;
               case 30 -> 55;
               case 31 -> 0;
               case 32 -> 39;
               case 33 -> 52;
               case 34 -> 31;
               case 35 -> 38;
               case 36 -> 44;
               case 37 -> 27;
               case 38 -> 15;
               case 39 -> 43;
               case 40 -> 41;
               case 41 -> 58;
               case 42 -> 6;
               case 43 -> 21;
               case 44 -> 5;
               case 45 -> 23;
               case 46 -> 63;
               case 47 -> 7;
               case 48 -> 35;
               case 49 -> 62;
               case 50 -> 24;
               case 51 -> 45;
               case 52 -> 29;
               case 53 -> 26;
               case 54 -> 11;
               case 55 -> 34;
               case 56 -> 49;
               case 57 -> 40;
               case 58 -> 30;
               case 59 -> 1;
               case 60 -> 22;
               case 61 -> 36;
               case 62 -> 16;
               default -> 59;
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
      j[0] = (String)Constants.cs<"c",28730>();
      var10000[1] = (String)Constants.cs<"c",28731>();
      var10000[2] = int.class;
      k[2] = (String)Constants.cs<"c",28732>();
      var10000[3] = (String)Constants.cs<"c",28733>();
      var10000[4] = (String)Constants.cs<"c",28734>();
      var10000[5] = (String)Constants.cs<"c",28735>();
      var10000[6] = (String)Constants.cs<"c",28736>();
      var10000[7] = (String)Constants.cs<"c",28737>();
      var10000[8] = (String)Constants.cs<"c",28738>();
      var10000[9] = void.class;
      k[9] = (String)Constants.cs<"c",28739>();
      var10000[10] = (String)Constants.cs<"c",28740>();
      var10000[11] = (String)Constants.cs<"c",28741>();
      var10000[12] = (String)Constants.cs<"c",28742>();
      var10000[13] = (String)Constants.cs<"c",28743>();
      var10000[14] = (String)Constants.cs<"c",28744>();
      var10000[15] = (String)Constants.cs<"c",28745>();
      var10000[16] = double.class;
      k[16] = (String)Constants.cs<"c",28746>();
      var10000[17] = (String)Constants.cs<"c",28747>();
      var10000[18] = (String)Constants.cs<"c",28748>();
      var10000[19] = (String)Constants.cs<"c",28749>();
      var10000[20] = (String)Constants.cs<"c",28750>();
      var10000[21] = (String)Constants.cs<"c",28751>();
      var10000[22] = (String)Constants.cs<"c",28752>();
      var10000[23] = (String)Constants.cs<"c",28753>();
      var10000[24] = (String)Constants.cs<"c",28754>();
      var10000[25] = (String)Constants.cs<"c",28755>();
      var10000[26] = (String)Constants.cs<"c",28756>();
      var10000[27] = boolean.class;
      k[27] = (String)Constants.cs<"c",28757>();
      var10000[28] = (String)Constants.cs<"c",28758>();
      var10000[29] = (String)Constants.cs<"c",28759>();
      var10000[30] = (String)Constants.cs<"c",28760>();
      var10000[31] = (String)Constants.cs<"c",28761>();
      var10000[32] = (String)Constants.cs<"c",28762>();
      var10000[33] = (String)Constants.cs<"c",28763>();
      var10000[34] = float.class;
      k[34] = (String)Constants.cs<"c",28764>();
      var10000[35] = (String)Constants.cs<"c",28765>();
      var10000[36] = (String)Constants.cs<"c",28766>();
      var10000[37] = (String)Constants.cs<"c",28767>();
      var10000[38] = (String)Constants.cs<"c",28768>();
      var10000[39] = (String)Constants.cs<"c",28769>();
      var10000[40] = (String)Constants.cs<"c",28770>();
      var10000[41] = (String)Constants.cs<"c",28771>();
      var10000[42] = (String)Constants.cs<"c",28772>();
      var10000[43] = (String)Constants.cs<"c",28773>();
      var10000[44] = (String)Constants.cs<"c",28774>();
      var10000[45] = (String)Constants.cs<"c",28775>();
      var10000[46] = (String)Constants.cs<"c",28776>();
      var10000[47] = (String)Constants.cs<"c",28777>();
      var10000[48] = long.class;
      k[48] = (String)Constants.cs<"c",28778>();
      var10000[49] = (String)Constants.cs<"c",28779>();
      var10000[50] = (String)Constants.cs<"c",28780>();
      var10000[51] = (String)Constants.cs<"c",28781>();
      var10000[52] = (String)Constants.cs<"c",28782>();
      var10000[53] = (String)Constants.cs<"c",28783>();
      var10000[54] = (String)Constants.cs<"c",28784>();
      var10000[55] = (String)Constants.cs<"c",28785>();
      var10000[56] = (String)Constants.cs<"c",28786>();
      var10000[57] = (String)Constants.cs<"c",28787>();
      var10000[58] = (String)Constants.cs<"c",28788>();
      var10000[59] = (String)Constants.cs<"c",28789>();
      var10000[60] = (String)Constants.cs<"c",28790>();
      var10000[61] = (String)Constants.cs<"c",28791>();
      var10000[62] = (String)Constants.cs<"c",28792>();
      var10000[63] = (String)Constants.cs<"c",28793>();
      var10000[64] = (String)Constants.cs<"c",28794>();
      var10000[65] = (String)Constants.cs<"c",28795>();
      var10000[66] = (String)Constants.cs<"c",28796>();
      var10000[67] = (String)Constants.cs<"c",28797>();
      var10000[68] = (String)Constants.cs<"c",28798>();
      var10000[69] = (String)Constants.cs<"c",28799>();
      var10000[70] = (String)Constants.cs<"c",28800>();
      var10000[71] = (String)Constants.cs<"c",28801>();
      var10000[72] = (String)Constants.cs<"c",28802>();
      var10000[73] = (String)Constants.cs<"c",28803>();
      var10000[74] = (String)Constants.cs<"c",28804>();
      var10000[75] = (String)Constants.cs<"c",28805>();
      var10000[76] = (String)Constants.cs<"c",28806>();
      var10000[77] = (String)Constants.cs<"c",28807>();
      var10000[78] = (String)Constants.cs<"c",28808>();
      var10000[79] = (String)Constants.cs<"c",28809>();
      var10000[80] = (String)Constants.cs<"c",28810>();
      var10000[81] = (String)Constants.cs<"c",28811>();
      var10000[82] = (String)Constants.cs<"c",28812>();
      var10000[83] = (String)Constants.cs<"c",28813>();
      var10000[84] = (String)Constants.cs<"c",28814>();
      var10000[85] = (String)Constants.cs<"c",28815>();
      var10000[86] = (String)Constants.cs<"c",28816>();
      var10000[87] = (String)Constants.cs<"c",28817>();
      var10000[88] = (String)Constants.cs<"c",28818>();
      var10000[89] = (String)Constants.cs<"c",28819>();
      var10000[90] = (String)Constants.cs<"c",28820>();
      var10000[91] = (String)Constants.cs<"c",28821>();
      var10000[92] = (String)Constants.cs<"c",28822>();
      var10000[93] = (String)Constants.cs<"c",28823>();
      var10000[94] = (String)Constants.cs<"c",28824>();
      var10000[95] = (String)Constants.cs<"c",28825>();
      var10000[96] = (String)Constants.cs<"c",28826>();
      var10000[97] = (String)Constants.cs<"c",28827>();
      var10000[98] = (String)Constants.cs<"c",28828>();
      var10000[99] = (String)Constants.cs<"c",28829>();
      var10000[100] = (String)Constants.cs<"c",28830>();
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

            if (var12.getName().equals((String)Constants.cs<"c",28831>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28832>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",47097>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",28833>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",47098>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",28834>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28835>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28836>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",47099>(), 0L);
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
         if (var8 != 216 && var8 != 'R' && var8 != 231 && var8 != 196) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 233) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28837>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28838>()))
            .append((String)Constants.cs<"c",28839>())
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
            (String)Constants.cs<"c",28840>() + (String)Constants.cs<"c",28841>() + var1 + (String)Constants.cs<"c",28842>() + var2.toString(), var5
         );
      }
   }
}
