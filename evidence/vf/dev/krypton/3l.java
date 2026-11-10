package dev.krypton;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11280;

public class 3L {
   public static final int 8;
   private static final 7B 7;
   private static final class_11280 5;
   private static final long a = d.a(-6772465087790648971L, 3503996031935296841L, MethodHandles.lookup().lookupClass()).a(4433790304543L);
   private static final Object[] b = new Object[48];
   private static final String[] c = new String[48];

   public static void _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      a<"X">(a<"Y">((long)Constants.cl<"c",10821>(), var1), (long)Constants.cl<"c",10822>(), var1);
   }

   public static GpuBufferSlice _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 15
      // 004: aaload
      // 005: checkcast java/lang/Boolean
      // 008: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00b: istore 9
      // 00d: dup
      // 00e: bipush 13
      // 010: aaload
      // 011: checkcast java/lang/Long
      // 014: invokevirtual java/lang/Long.longValue ()J
      // 017: lstore 7
      // 019: pop
      // 01a: getstatic dev/krypton/3L.a J
      // 01d: lload 7
      // 01f: lxor
      // 020: lstore 7
      // 022: lload 7
      // 024: dup2
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10823 ]
      // 028: lxor
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10824 ]
      // 02c: land
      // 02d: lstore 20
      // 02f: dup2
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10825 ]
      // 033: lxor
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10826 ]
      // 037: land
      // 038: lstore 22
      // 03a: dup2
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10827 ]
      // 03e: lxor
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10828 ]
      // 042: land
      // 043: lstore 24
      // 045: dup2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10829 ]
      // 049: lxor
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10830 ]
      // 04d: land
      // 04e: lstore 26
      // 050: pop2
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10831 ]
      // 054: lload 7
      // 056: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 0
      // 05c: bipush 16
      // 05e: aaload
      // 05f: checkcast java/lang/Float
      // 062: invokevirtual java/lang/Float.floatValue ()F
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10832 ]
      // 068: lload 7
      // 06a: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10833 ]
      // 072: lload 7
      // 074: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 0
      // 07a: bipush 17
      // 07c: aaload
      // 07d: checkcast java/lang/Float
      // 080: invokevirtual java/lang/Float.floatValue ()F
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10834 ]
      // 086: lload 7
      // 088: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10835 ]
      // 090: lload 7
      // 092: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: lload 22
      // 099: bipush 1
      // 09a: anewarray 4
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10836 ]
      // 0a9: lload 7
      // 0ab: invokedynamic E (Ljava/lang/Object;JJ)F bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10837 ]
      // 0b3: lload 7
      // 0b5: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10838 ]
      // 0bd: lload 7
      // 0bf: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 20
      // 0c6: bipush 1
      // 0c7: anewarray 4
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10839 ]
      // 0d6: lload 7
      // 0d8: invokedynamic E (Ljava/lang/Object;JJ)F bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10840 ]
      // 0e0: lload 7
      // 0e2: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: invokestatic dev/krypton/7H.6 ()Z
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10841 ]
      // 0ed: lload 7
      // 0ef: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: lload 26
      // 0f6: bipush 1
      // 0f7: anewarray 4
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10842 ]
      // 106: lload 7
      // 108: invokedynamic E (Ljava/lang/Object;JJ)F bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10843 ]
      // 110: lload 7
      // 112: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: istore 28
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10844 ]
      // 11c: lload 7
      // 11e: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: lload 24
      // 125: bipush 1
      // 126: anewarray 4
      // 129: dup_x2
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12f: bipush 0
      // 130: swap
      // 131: aastore
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10845 ]
      // 135: lload 7
      // 137: invokedynamic E (Ljava/lang/Object;JJ)F bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: iload 28
      // 13e: ifeq 2ff
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10846 ]
      // 144: lload 7
      // 146: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10847 ]
      // 14e: lload 7
      // 150: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 0
      // 156: bipush 0
      // 157: aaload
      // 158: checkcast java/lang/Float
      // 15b: invokevirtual java/lang/Float.floatValue ()F
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10848 ]
      // 161: lload 7
      // 163: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10849 ]
      // 16b: lload 7
      // 16d: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 0
      // 173: bipush 1
      // 174: aaload
      // 175: checkcast java/lang/Float
      // 178: invokevirtual java/lang/Float.floatValue ()F
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10850 ]
      // 17e: lload 7
      // 180: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10851 ]
      // 188: lload 7
      // 18a: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: aload 0
      // 190: bipush 2
      // 191: aaload
      // 192: checkcast java/lang/Float
      // 195: invokevirtual java/lang/Float.floatValue ()F
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10852 ]
      // 19b: lload 7
      // 19d: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10853 ]
      // 1a5: lload 7
      // 1a7: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 0
      // 1ad: bipush 3
      // 1ae: aaload
      // 1af: checkcast java/lang/Float
      // 1b2: invokevirtual java/lang/Float.floatValue ()F
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10854 ]
      // 1b8: lload 7
      // 1ba: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10855 ]
      // 1c2: lload 7
      // 1c4: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: aload 0
      // 1ca: bipush 4
      // 1cb: aaload
      // 1cc: checkcast java/lang/Float
      // 1cf: invokevirtual java/lang/Float.floatValue ()F
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10856 ]
      // 1d5: lload 7
      // 1d7: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10857 ]
      // 1df: lload 7
      // 1e1: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: aload 0
      // 1e7: bipush 5
      // 1e8: aaload
      // 1e9: checkcast java/lang/Float
      // 1ec: invokevirtual java/lang/Float.floatValue ()F
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10858 ]
      // 1f2: lload 7
      // 1f4: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10859 ]
      // 1fc: lload 7
      // 1fe: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 0
      // 204: bipush 6
      // 206: aaload
      // 207: checkcast java/lang/Float
      // 20a: invokevirtual java/lang/Float.floatValue ()F
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10860 ]
      // 210: lload 7
      // 212: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10861 ]
      // 21a: lload 7
      // 21c: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: aload 0
      // 222: bipush 7
      // 224: aaload
      // 225: checkcast java/lang/Float
      // 228: invokevirtual java/lang/Float.floatValue ()F
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10862 ]
      // 22e: lload 7
      // 230: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10863 ]
      // 238: lload 7
      // 23a: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: aload 0
      // 240: bipush 8
      // 242: aaload
      // 243: checkcast dev/krypton/2l
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10864 ]
      // 249: lload 7
      // 24b: invokedynamic H (Ljava/lang/Object;Ldev/krypton/2l;JJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10865 ]
      // 253: lload 7
      // 255: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: aload 0
      // 25b: bipush 9
      // 25d: aaload
      // 25e: checkcast dev/krypton/2l
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10866 ]
      // 264: lload 7
      // 266: invokedynamic H (Ljava/lang/Object;Ldev/krypton/2l;JJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10867 ]
      // 26e: lload 7
      // 270: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: aload 0
      // 276: bipush 10
      // 278: aaload
      // 279: checkcast dev/krypton/2l
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10868 ]
      // 27f: lload 7
      // 281: invokedynamic H (Ljava/lang/Object;Ldev/krypton/2l;JJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10869 ]
      // 289: lload 7
      // 28b: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: aload 0
      // 291: bipush 11
      // 293: aaload
      // 294: checkcast java/lang/Float
      // 297: invokevirtual java/lang/Float.floatValue ()F
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10870 ]
      // 29d: lload 7
      // 29f: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10871 ]
      // 2a7: lload 7
      // 2a9: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: aload 0
      // 2af: bipush 12
      // 2b1: aaload
      // 2b2: checkcast java/lang/Float
      // 2b5: invokevirtual java/lang/Float.floatValue ()F
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10872 ]
      // 2bb: lload 7
      // 2bd: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10873 ]
      // 2c5: lload 7
      // 2c7: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: aload 0
      // 2cd: bipush 14
      // 2cf: aaload
      // 2d0: checkcast java/lang/Float
      // 2d3: invokevirtual java/lang/Float.floatValue ()F
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10874 ]
      // 2d9: lload 7
      // 2db: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10875 ]
      // 2e3: lload 7
      // 2e5: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: iload 9
      // 2ec: ifeq 302
      // 2ef: goto 2f6
      // 2f2: invokestatic dev/krypton/3L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f5: athrow
      // 2f6: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 171 ]
      // 2f8: goto 2ff
      // 2fb: invokestatic dev/krypton/3L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fe: athrow
      // 2ff: goto 304
      // 302: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 172 ]
      // 304: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10876 ]
      // 307: lload 7
      // 309: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10877 ]
      // 311: lload 7
      // 313: invokedynamic Y (JJ)Lnet/minecraft/class_11280; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10878 ]
      // 31b: lload 7
      // 31d: invokedynamic Y (JJ)Ldev/krypton/7B; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10879 ]
      // 325: lload 7
      // 327: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/3L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: areturn
   }

   static {
      a.b804821ee8d998c32.a.init(3L.class, 162);
      long var11 = a ^ 130852104287671L;
      a();
      Cipher var8;
      Cipher var10000 = var8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var9 = 1; var9 < 8; var9++) {
         var10003[var9] = (byte)(var11 << var9 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var10 = var8.doFinal(" :èbZ\u0010¨\u0097É44\u0097\u0001Üu%\n\u000bËÖ\u001e\b\f¾".getBytes("ISO-8859-1"));
      String var15 = a(var10).intern();
      byte var10001 = -1;
      String var7 = var15;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var11 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -1401733845855691019L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var17 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var17;
      8 = a<"X">(
         a<"X">(
            a<"X">(
               a<"X">(
                  a<"X">(
                     a<"X">(
                        a<"X">(
                           a<"X">(a<"X">(new Std140SizeCalculator(), 4612804452218334838L, var11), 4612804452218334838L, var11), 4612804452218334838L, var11
                        ),
                        4612804452218334838L,
                        var11
                     ),
                     4612804452218334838L,
                     var11
                  ),
                  4612804452218334838L,
                  var11
               ),
               4612804452218334838L,
               var11
            ),
            4612804452218334838L,
            var11
         ),
         4615878019908864889L,
         var11
      );
      7 = new 7B();
      5 = new class_11280(var7, a<"Y">(4615738521010668279L, var11), (int)var0);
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
         if ((var5 = (int)Constants.ci<"c",1231>() & var0[var4]) < 192) {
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

   private static native int a(long var0, long var2);

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",7130>();
      var10000[1] = void.class;
      c[1] = (String)Constants.cs<"c",7131>();
      var10000[2] = (String)Constants.cs<"c",7132>();
      var10000[3] = (String)Constants.cs<"c",7133>();
      var10000[4] = float.class;
      c[4] = (String)Constants.cs<"c",7134>();
      var10000[5] = (String)Constants.cs<"c",7135>();
      var10000[6] = (String)Constants.cs<"c",7136>();
      var10000[7] = (String)Constants.cs<"c",7137>();
      var10000[8] = (String)Constants.cs<"c",7138>();
      var10000[9] = (String)Constants.cs<"c",7139>();
      var10000[10] = (String)Constants.cs<"c",7140>();
      var10000[11] = (String)Constants.cs<"c",7141>();
      var10000[12] = (String)Constants.cs<"c",7142>();
      var10000[13] = int.class;
      c[13] = (String)Constants.cs<"c",7143>();
      var10000[14] = (String)Constants.cs<"c",7144>();
      var10000[15] = (String)Constants.cs<"c",7145>();
      var10000[16] = (String)Constants.cs<"c",7146>();
      var10000[17] = (String)Constants.cs<"c",7147>();
      var10000[18] = (String)Constants.cs<"c",7148>();
      var10000[19] = (String)Constants.cs<"c",7149>();
      var10000[20] = (String)Constants.cs<"c",7150>();
      var10000[21] = (String)Constants.cs<"c",7151>();
      var10000[22] = (String)Constants.cs<"c",7152>();
      var10000[23] = (String)Constants.cs<"c",7153>();
      var10000[24] = (String)Constants.cs<"c",7154>();
      var10000[25] = (String)Constants.cs<"c",7155>();
      var10000[26] = (String)Constants.cs<"c",7156>();
      var10000[27] = (String)Constants.cs<"c",7157>();
      var10000[28] = (String)Constants.cs<"c",7158>();
      var10000[29] = (String)Constants.cs<"c",7159>();
      var10000[30] = (String)Constants.cs<"c",7160>();
      var10000[31] = (String)Constants.cs<"c",7161>();
      var10000[32] = (String)Constants.cs<"c",7162>();
      var10000[33] = (String)Constants.cs<"c",7163>();
      var10000[34] = (String)Constants.cs<"c",7164>();
      var10000[35] = (String)Constants.cs<"c",7165>();
      var10000[36] = (String)Constants.cs<"c",7166>();
      var10000[37] = (String)Constants.cs<"c",7167>();
      var10000[38] = (String)Constants.cs<"c",7168>();
      var10000[39] = (String)Constants.cs<"c",7169>();
      var10000[40] = (String)Constants.cs<"c",7170>();
      var10000[41] = (String)Constants.cs<"c",7171>();
      var10000[42] = (String)Constants.cs<"c",7172>();
      var10000[43] = (String)Constants.cs<"c",7173>();
      var10000[44] = (String)Constants.cs<"c",7174>();
      var10000[45] = (String)Constants.cs<"c",7175>();
      var10000[46] = (String)Constants.cs<"c",7176>();
      var10000[47] = (String)Constants.cs<"c",7177>();
   }

   private static native Class b(long var0, long var2);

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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",7178>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",7179>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",10880>(), 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",7180>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10881>(), 0L);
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
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",7181>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",7182>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",7183>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10882>(), 0L);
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
         if (var8 != 208 && var8 != 'H' && var8 != 'Y' && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",7184>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",7185>()))
            .append((String)Constants.cs<"c",7186>())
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",7187>() + (String)Constants.cs<"c",7188>() + var1 + (String)Constants.cs<"c",7189>() + var2.toString(), var5
         );
      }
   }
}
