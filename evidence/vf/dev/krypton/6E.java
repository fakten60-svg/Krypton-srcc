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

public record 6e(String 6, String 7, String 4, byte[] 1) {
   public static final int 3;
   private static final long a = dev.krypton.d.a(1158105144800168817L, -4344994348284124714L, MethodHandles.lookup().lookupClass()).a(97666273726536L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[28];
   private static final String[] i = new String[28];

   public static 6e _/* $VF was: 4*/(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6e.a J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38022 ]
      // 006: lxor
      // 007: lstore 1
      // 008: invokestatic dev/krypton/2H.1 ()I
      // 00b: istore 3
      // 00c: aload 0
      // 00d: iload 3
      // 00e: ifeq 038
      // 011: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4521 ]
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38023 ]
      // 016: lload 1
      // 017: lxor
      // 018: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38024 ]
      // 020: lload 1
      // 021: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifeq 05b
      // 029: goto 030
      // 02c: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 02f: athrow
      // 030: aload 0
      // 031: goto 038
      // 034: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 037: athrow
      // 038: iload 3
      // 039: ifeq 07e
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38025 ]
      // 03f: lload 1
      // 040: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4522 ]
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38026 ]
      // 04a: lload 1
      // 04b: lxor
      // 04c: invokedynamic f (IJ)I bsm=dev/krypton/6e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: if_icmple 073
      // 054: goto 05b
      // 057: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 05a: athrow
      // 05b: new java/lang/IllegalArgumentException
      // 05e: dup
      // 05f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4523 ]
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38027 ]
      // 064: lload 1
      // 065: lxor
      // 066: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 06e: athrow
      // 06f: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 072: athrow
      // 073: aload 0
      // 074: bipush 4
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38028 ]
      // 078: lload 1
      // 079: invokedynamic Å (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38029 ]
      // 081: lload 1
      // 082: invokedynamic ñ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38030 ]
      // 08a: lload 1
      // 08b: invokedynamic Å (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: astore 4
      // 092: aload 4
      // 094: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4524 ]
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38031 ]
      // 099: lload 1
      // 09a: lxor
      // 09b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38032 ]
      // 0a3: lload 1
      // 0a4: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38033 ]
      // 0ac: lload 1
      // 0ad: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: astore 5
      // 0b4: aload 5
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38034 ]
      // 0b9: lload 1
      // 0ba: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4525 ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38035 ]
      // 0c4: lload 1
      // 0c5: lxor
      // 0c6: invokedynamic f (IJ)I bsm=dev/krypton/6e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: if_icmple 0e6
      // 0ce: new java/lang/IllegalArgumentException
      // 0d1: dup
      // 0d2: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4526 ]
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38036 ]
      // 0d7: lload 1
      // 0d8: lxor
      // 0d9: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0e1: athrow
      // 0e2: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e5: athrow
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38037 ]
      // 0e9: lload 1
      // 0ea: invokedynamic ñ (JJ)Ljava/util/Base64$Decoder; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aload 5
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38038 ]
      // 0f4: lload 1
      // 0f5: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: astore 6
      // 0fc: aload 6
      // 0fe: iload 3
      // 0ff: ifeq 116
      // 102: arraylength
      // 103: ifeq 126
      // 106: goto 10d
      // 109: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 10c: athrow
      // 10d: aload 6
      // 10f: goto 116
      // 112: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 115: athrow
      // 116: arraylength
      // 117: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4527 ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38039 ]
      // 11c: lload 1
      // 11d: lxor
      // 11e: invokedynamic f (IJ)I bsm=dev/krypton/6e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: if_icmple 13e
      // 126: new java/lang/IllegalArgumentException
      // 129: dup
      // 12a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4528 ]
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38040 ]
      // 12f: lload 1
      // 130: lxor
      // 131: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 139: athrow
      // 13a: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 13d: athrow
      // 13e: new dev/krypton/6e
      // 141: dup
      // 142: aload 4
      // 144: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4529 ]
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38041 ]
      // 149: lload 1
      // 14a: lxor
      // 14b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38042 ]
      // 153: lload 1
      // 154: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38043 ]
      // 15c: lload 1
      // 15d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38044 ]
      // 165: lload 1
      // 166: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 4
      // 16d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4530 ]
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38045 ]
      // 172: lload 1
      // 173: lxor
      // 174: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38046 ]
      // 17c: lload 1
      // 17d: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38047 ]
      // 185: lload 1
      // 186: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38048 ]
      // 18e: lload 1
      // 18f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 4
      // 196: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4531 ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38049 ]
      // 19b: lload 1
      // 19c: lxor
      // 19d: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/6e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38050 ]
      // 1a5: lload 1
      // 1a6: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38051 ]
      // 1ae: lload 1
      // 1af: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38052 ]
      // 1b7: lload 1
      // 1b8: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 6
      // 1bf: invokespecial dev/krypton/6e.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V
      // 1c2: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 1c5: ifnonnull 1d6
      // 1c8: iinc 3 1
      // 1cb: iload 3
      // 1cc: invokestatic dev/krypton/2H.0 (I)V
      // 1cf: goto 1d6
      // 1d2: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d5: athrow
      // 1d6: areturn
   }

   public boolean _/* $VF was: 9*/(String param1, String param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6e.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38053 ]
      // 06: lxor
      // 07: lstore 4
      // 09: invokestatic dev/krypton/2H.5 ()I
      // 0c: istore 6
      // 0e: aload 0
      // 0f: iload 6
      // 11: ifne 3a
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38054 ]
      // 17: lload 4
      // 19: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38055 ]
      // 21: lload 4
      // 23: invokedynamic Å (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifne ba
      // 2b: goto 32
      // 2e: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 31: athrow
      // 32: aload 0
      // 33: goto 3a
      // 36: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 39: athrow
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38056 ]
      // 3d: lload 4
      // 3f: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: iload 6
      // 46: ifne 70
      // 49: aload 1
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38057 ]
      // 4d: lload 4
      // 4f: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ifeq ba
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5d: athrow
      // 5e: aload 0
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38058 ]
      // 62: lload 4
      // 64: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: goto 70
      // 6c: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 6f: athrow
      // 70: iload 6
      // 72: ifne 9c
      // 75: aload 2
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38059 ]
      // 79: lload 4
      // 7b: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ifeq ba
      // 83: goto 8a
      // 86: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 89: athrow
      // 8a: aload 0
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38060 ]
      // 8e: lload 4
      // 90: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: goto 9c
      // 98: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 9b: athrow
      // 9c: aload 3
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38061 ]
      // a0: lload 4
      // a2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6e.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: iload 6
      // a9: ifne b7
      // ac: ifeq ba
      // af: goto b6
      // b2: invokestatic dev/krypton/6e.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // b5: athrow
      // b6: bipush 1
      // b7: goto bb
      // ba: bipush 0
      // bb: ireturn
   }

   public String _/* $VF was: 2*/() {
      long var1 = a ^ (long)Constants.cl<"c",38062>();
      return c<"æ">(this, (long)Constants.cl<"c",38063>(), var1);
   }

   public String _/* $VF was: 0*/() {
      long var1 = a ^ (long)Constants.cl<"c",38064>();
      return c<"æ">(this, (long)Constants.cl<"c",38065>(), var1);
   }

   public String _/* $VF was: 1*/() {
      long var1 = a ^ (long)Constants.cl<"c",38066>();
      return c<"æ">(this, (long)Constants.cl<"c",38067>(), var1);
   }

   public byte[] _/* $VF was: 3*/() {
      long var1 = a ^ (long)Constants.cl<"c",38068>();
      return c<"æ">(this, (long)Constants.cl<"c",38069>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(6e.class, 24);
      a();
      long var11 = a ^ 121555474039033L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "mÜ¨\u0003\u0091ã\u009a,\u00165ÔiA\u009a\"rJTÅ«\u0006ù´À\u0089Ä\u0016wb\\\u0012¼=Bw_t\u0092\r^IpÂÿ?Àæ\u007f\u0010ÕºeïY$ã\u0093\u0093Uð+QÝ¿n\u0010ãÒáIïmÝ=\u0006í*Öc\u00169L\u0010Þ\u008b\fn\u0013~V\u0014\u0001cb¨=\u0096\u0094.\u0010\u0014\u0010Ñ\u0004\u001c\u0089 ×\u0082ÈR\u0097÷z\u0016Ú8¦øaMFàN\u0092k\u001fÖÕ0\u0087\fÜ,%gZ\u009a\u008f\u0096\u001e7Ç\u008e¸º§b\u0089%9\u0014P\u009aªks4\\(\u0014\u008c\u007f\u0004ÓÊ\u00042²ó$«\u0005";
      int var19 = "mÜ¨\u0003\u0091ã\u009a,\u00165ÔiA\u009a\"rJTÅ«\u0006ù´À\u0089Ä\u0016wb\\\u0012¼=Bw_t\u0092\r^IpÂÿ?Àæ\u007f\u0010ÕºeïY$ã\u0093\u0093Uð+QÝ¿n\u0010ãÒáIïmÝ=\u0006í*Öc\u00169L\u0010Þ\u008b\fn\u0013~V\u0014\u0001cb¨=\u0096\u0094.\u0010\u0014\u0010Ñ\u0004\u001c\u0089 ×\u0082ÈR\u0097÷z\u0016Ú8¦øaMFàN\u0092k\u001fÖÕ0\u0087\fÜ,%gZ\u009a\u008f\u0096\u001e7Ç\u008e¸º§b\u0089%9\u0014P\u009aªks4\\(\u0014\u008c\u007f\u0004ÓÊ\u00042²ó$«\u0005"
         .length();
      char var16 = '0';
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
                     b = var20;
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "P±sí÷ý\u00104Ï\u0087\u0089°éYó\t";
                     int var5 = "P±sí÷ý\u00104Ï\u0087\u0089°éYó\t".length();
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
                                    e = var6;
                                    f = new Integer[4];
                                    3 = b<"f">(452, var11 ^ 7647942029482975255L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "_o[ÐnÌ¯e26y£\u0088\u0081\u0092\u0092";
                                 var5 = "_o[ÐnÌ¯e26y£\u0088\u0081\u0092\u0092".length();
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

                  var17 = "1QXPhC9Éë\u0001 \u0096\"gÜ¨\u009dØÛ\u0013ú¶KfäV£e\u0002ò#Co\u0093Aa\u0080V\u0013â\u0006Û\u0095Æ±ÎÊúBiµð·\u0015\u009bT\u0010X\u0090¡Ôâç\u007f¾Ïúf¼\u0098\u009aÁ¼";
                  var19 = "1QXPhC9Éë\u0001 \u0096\"gÜ¨\u009dØÛ\u0013ú¶KfäV£e\u0002ò#Co\u0093Aa\u0080V\u0013â\u0006Û\u0095Æ±ÎÊúBiµð·\u0015\u009bT\u0010X\u0090¡Ôâç\u007f¾Ïúf¼\u0098\u009aÁ¼"
                     .length();
                  var16 = '8';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static native String a(byte[] var0);

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",38070>()) ^ (int)Constants.ci<"c",4532>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",22691>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22692>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",22693>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",22694>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
            (String)Constants.cs<"c",22695>() + (String)Constants.cs<"c",22696>() + var1 + (String)Constants.cs<"c",22697>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",38071>()) ^ (int)Constants.ci<"c",4533>();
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",22698>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22699>()),
                  new IvParameterSpec(new byte[8])
               };
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",22700>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4534>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4535>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4536>()) << 8
            | var10[7] & (int)Constants.ci<"c",4537>();
         f[var3] = var15;
      }

      return f[var3];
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
            (String)Constants.cs<"c",22701>() + (String)Constants.cs<"c",22702>() + var1 + (String)Constants.cs<"c",22703>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 24;
               case 2 -> 62;
               case 3 -> 8;
               case 4 -> 40;
               case 5 -> 5;
               case 6 -> 7;
               case 7 -> 27;
               case 8 -> 59;
               case 9 -> 44;
               case 10 -> 46;
               case 11 -> 1;
               case 12 -> 54;
               case 13 -> 50;
               case 14 -> 20;
               case 15 -> 51;
               case 16 -> 18;
               case 17 -> 4;
               case 18 -> 60;
               case 19 -> 31;
               case 20 -> 48;
               case 21 -> 9;
               case 22 -> 34;
               case 23 -> 2;
               case 24 -> 37;
               case 25 -> 58;
               case 26 -> 32;
               case 27 -> 25;
               case 28 -> 3;
               case 29 -> 41;
               case 30 -> 6;
               case 31 -> 36;
               case 32 -> 52;
               case 33 -> 61;
               case 34 -> 35;
               case 35 -> 12;
               case 36 -> 30;
               case 37 -> 19;
               case 38 -> 56;
               case 39 -> 11;
               case 40 -> 23;
               case 41 -> 28;
               case 42 -> 45;
               case 43 -> 39;
               case 44 -> 47;
               case 45 -> 0;
               case 46 -> 15;
               case 47 -> 43;
               case 48 -> 42;
               case 49 -> 14;
               case 50 -> 63;
               case 51 -> 49;
               case 52 -> 55;
               case 53 -> 16;
               case 54 -> 22;
               case 55 -> 29;
               case 56 -> 53;
               case 57 -> 10;
               case 58 -> 33;
               case 59 -> 26;
               case 60 -> 13;
               case 61 -> 21;
               case 62 -> 57;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",22704>();
      var10000[1] = (String)Constants.cs<"c",22705>();
      var10000[2] = (String)Constants.cs<"c",22706>();
      var10000[3] = (String)Constants.cs<"c",22707>();
      var10000[4] = (String)Constants.cs<"c",22708>();
      var10000[5] = (String)Constants.cs<"c",22709>();
      var10000[6] = (String)Constants.cs<"c",22710>();
      var10000[7] = (String)Constants.cs<"c",22711>();
      var10000[8] = int.class;
      i[8] = (String)Constants.cs<"c",22712>();
      var10000[9] = boolean.class;
      i[9] = (String)Constants.cs<"c",22713>();
      var10000[10] = (String)Constants.cs<"c",22714>();
      var10000[11] = (String)Constants.cs<"c",22715>();
      var10000[12] = (String)Constants.cs<"c",22716>();
      var10000[13] = (String)Constants.cs<"c",22717>();
      var10000[14] = (String)Constants.cs<"c",22718>();
      var10000[15] = (String)Constants.cs<"c",22719>();
      var10000[16] = (String)Constants.cs<"c",22720>();
      var10000[17] = (String)Constants.cs<"c",22721>();
      var10000[18] = (String)Constants.cs<"c",22722>();
      var10000[19] = (String)Constants.cs<"c",22723>();
      var10000[20] = (String)Constants.cs<"c",22724>();
      var10000[21] = (String)Constants.cs<"c",22725>();
      var10000[22] = (String)Constants.cs<"c",22726>();
      var10000[23] = (String)Constants.cs<"c",22727>();
      var10000[24] = (String)Constants.cs<"c",22728>();
      var10000[25] = (String)Constants.cs<"c",22729>();
      var10000[26] = (String)Constants.cs<"c",22730>();
      var10000[27] = (String)Constants.cs<"c",22731>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",22732>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",22733>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",38072>(), 0L);
            }
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",22734>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",38073>(), 0L);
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
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",22735>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",22736>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",22737>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",38074>(), 0L);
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
         if (var8 != 230 && var8 != 253 && var8 != 'f' && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",22738>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",22739>()))
            .append((String)Constants.cs<"c",22740>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",22741>() + (String)Constants.cs<"c",22742>() + var1 + (String)Constants.cs<"c",22743>() + var2.toString(), var5
         );
      }
   }
}
