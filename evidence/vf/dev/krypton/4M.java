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
import net.minecraft.class_1937;
import net.minecraft.class_2680;
import net.minecraft.class_2791;

public class 4m {
   private final class_1937 7;
   private class_2791 4;
   private static final long a = dev.krypton.d.a(-4050938698705661532L, 7661430003928757059L, MethodHandles.lookup().lookupClass()).a(9745952682585L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[31];
   private static final String[] f = new String[31];

   public _m/* $VF was: 4m*/(long var1) {
      var1 = a ^ var1;
      super();
      this.7 = b<"v">(b<"Y">((long)Constants.cl<"c",20806>(), var1), (long)Constants.cl<"c",20807>(), var1);
   }

   public class_2680 _/* $VF was: 8*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 5
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 2
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: pop
      // 02c: getstatic dev/krypton/4m.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 035: astore 7
      // 037: aload 0
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20808 ]
      // 03b: lload 3
      // 03c: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iload 5
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20809 ]
      // 046: lload 3
      // 047: invokedynamic ì (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 7
      // 04e: ifnonnull 075
      // 051: ifeq 072
      // 054: goto 05b
      // 057: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05a: athrow
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20810 ]
      // 05e: lload 3
      // 05f: invokedynamic Y (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20811 ]
      // 067: lload 3
      // 068: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: areturn
      // 06e: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: iload 2
      // 073: bipush 4
      // 074: ishr
      // 075: istore 8
      // 077: iload 6
      // 079: bipush 4
      // 07a: ishr
      // 07b: istore 9
      // 07d: aload 0
      // 07e: aload 7
      // 080: ifnonnull 11f
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20812 ]
      // 086: lload 3
      // 087: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifnull 117
      // 08f: goto 096
      // 092: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: aload 0
      // 097: aload 7
      // 099: ifnonnull 11f
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20813 ]
      // 0a6: lload 3
      // 0a7: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20814 ]
      // 0af: lload 3
      // 0b0: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20815 ]
      // 0b8: lload 3
      // 0b9: invokedynamic v (Ljava/lang/Object;JJ)I bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: iload 8
      // 0c0: if_icmpne 117
      // 0c3: goto 0ca
      // 0c6: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: aload 7
      // 0cd: ifnonnull 11f
      // 0d0: goto 0d7
      // 0d3: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d6: athrow
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20816 ]
      // 0da: lload 3
      // 0db: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20817 ]
      // 0e3: lload 3
      // 0e4: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20818 ]
      // 0ec: lload 3
      // 0ed: invokedynamic v (Ljava/lang/Object;JJ)I bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iload 9
      // 0f4: if_icmpne 117
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20819 ]
      // 102: lload 3
      // 103: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: astore 10
      // 10a: lload 3
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20820 ]
      // 10e: lcmp
      // 10f: ifge 141
      // 112: aload 7
      // 114: ifnull 141
      // 117: aload 0
      // 118: goto 11f
      // 11b: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11e: athrow
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20821 ]
      // 122: lload 3
      // 123: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iload 8
      // 12a: iload 9
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20822 ]
      // 12f: lload 3
      // 130: invokedynamic Y (JJ)Lnet/minecraft/class_2806; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: bipush 0
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20823 ]
      // 139: lload 3
      // 13a: invokedynamic ì (Ljava/lang/Object;IILjava/lang/Object;ZJJ)Lnet/minecraft/class_2791; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: astore 10
      // 141: aload 10
      // 143: aload 7
      // 145: ifnonnull 16b
      // 148: ifnonnull 169
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 151: athrow
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20824 ]
      // 155: lload 3
      // 156: invokedynamic Y (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20825 ]
      // 15e: lload 3
      // 15f: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: areturn
      // 165: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: aload 10
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20826 ]
      // 16e: lload 3
      // 16f: invokedynamic ì (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 10
      // 176: iload 5
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20827 ]
      // 17b: lload 3
      // 17c: invokedynamic ì (Ljava/lang/Object;IJJ)I bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aaload
      // 182: astore 11
      // 184: aload 7
      // 186: ifnonnull 1b8
      // 189: aload 11
      // 18b: ifnonnull 1ac
      // 18e: goto 195
      // 191: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 194: athrow
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20828 ]
      // 198: lload 3
      // 199: invokedynamic Y (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20829 ]
      // 1a1: lload 3
      // 1a2: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: areturn
      // 1a8: invokestatic dev/krypton/4m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: aload 10
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20830 ]
      // 1b2: lload 3
      // 1b3: invokedynamic Æ (Ljava/lang/Object;Lnet/minecraft/class_2791;JJ)V bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 11
      // 1ba: iload 2
      // 1bb: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2265 ]
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20831 ]
      // 1c0: lload 3
      // 1c1: lxor
      // 1c2: invokedynamic m (IJ)I bsm=dev/krypton/4m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: iand
      // 1c8: iload 5
      // 1ca: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2266 ]
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20832 ]
      // 1cf: lload 3
      // 1d0: lxor
      // 1d1: invokedynamic m (IJ)I bsm=dev/krypton/4m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: iand
      // 1d7: iload 6
      // 1d9: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2267 ]
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20833 ]
      // 1de: lload 3
      // 1df: lxor
      // 1e0: invokedynamic m (IJ)I bsm=dev/krypton/4m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: iand
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20834 ]
      // 1e9: lload 3
      // 1ea: invokedynamic ì (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=dev/krypton/4m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: areturn
   }

   static {
      a.b804821ee8d998c32.a.init(4m.class, 74);
      a();
      long var0 = a ^ 130991939955909L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "\u0080ä\u0090¹s+\u009f\u0007\u001a\u0083\u0081\u0015ACÉ¹";
      int var7 = "\u0080ä\u0090¹s+\u009f\u0007\u001a\u0083\u0081\u0015ACÉ¹".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[2];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",20835>()) ^ (int)Constants.ci<"c",2268>();
      if (c[var3] == null) {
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",11958>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",11959>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",11960>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2269>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2270>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2271>()) << 8
            | var10[7] & (int)Constants.ci<"c",2272>();
         c[var3] = var15;
      }

      return c[var3];
   }

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",11961>() + (String)Constants.cs<"c",11962>() + var1 + (String)Constants.cs<"c",11963>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 9;
               case 2 -> 32;
               case 3 -> 18;
               case 4 -> 33;
               case 5 -> 15;
               case 6 -> 41;
               case 7 -> 38;
               case 8 -> 11;
               case 9 -> 10;
               case 10 -> 24;
               case 11 -> 20;
               case 12 -> 39;
               case 13 -> 61;
               case 14 -> 44;
               case 15 -> 56;
               case 16 -> 25;
               case 17 -> 22;
               case 18 -> 4;
               case 19 -> 62;
               case 20 -> 63;
               case 21 -> 58;
               case 22 -> 42;
               case 23 -> 0;
               case 24 -> 37;
               case 25 -> 54;
               case 26 -> 7;
               case 27 -> 60;
               case 28 -> 19;
               case 29 -> 45;
               case 30 -> 46;
               case 31 -> 6;
               case 32 -> 1;
               case 33 -> 35;
               case 34 -> 47;
               case 35 -> 29;
               case 36 -> 53;
               case 37 -> 36;
               case 38 -> 52;
               case 39 -> 48;
               case 40 -> 8;
               case 41 -> 27;
               case 42 -> 3;
               case 43 -> 14;
               case 44 -> 26;
               case 45 -> 57;
               case 46 -> 51;
               case 47 -> 55;
               case 48 -> 12;
               case 49 -> 13;
               case 50 -> 28;
               case 51 -> 17;
               case 52 -> 59;
               case 53 -> 34;
               case 54 -> 43;
               case 55 -> 30;
               case 56 -> 16;
               case 57 -> 40;
               case 58 -> 23;
               case 59 -> 50;
               case 60 -> 2;
               case 61 -> 49;
               case 62 -> 21;
               default -> 31;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",11964>();
      var10000[1] = (String)Constants.cs<"c",11965>();
      var10000[2] = (String)Constants.cs<"c",11966>();
      var10000[3] = (String)Constants.cs<"c",11967>();
      var10000[4] = int.class;
      f[4] = (String)Constants.cs<"c",11968>();
      var10000[5] = (String)Constants.cs<"c",11969>();
      var10000[6] = boolean.class;
      f[6] = (String)Constants.cs<"c",11970>();
      var10000[7] = (String)Constants.cs<"c",11971>();
      var10000[8] = (String)Constants.cs<"c",11972>();
      var10000[9] = (String)Constants.cs<"c",11973>();
      var10000[10] = (String)Constants.cs<"c",11974>();
      var10000[11] = (String)Constants.cs<"c",11975>();
      var10000[12] = (String)Constants.cs<"c",11976>();
      var10000[13] = (String)Constants.cs<"c",11977>();
      var10000[14] = (String)Constants.cs<"c",11978>();
      var10000[15] = (String)Constants.cs<"c",11979>();
      var10000[16] = (String)Constants.cs<"c",11980>();
      var10000[17] = (String)Constants.cs<"c",11981>();
      var10000[18] = (String)Constants.cs<"c",11982>();
      var10000[19] = (String)Constants.cs<"c",11983>();
      var10000[20] = (String)Constants.cs<"c",11984>();
      var10000[21] = (String)Constants.cs<"c",11985>();
      var10000[22] = (String)Constants.cs<"c",11986>();
      var10000[23] = (String)Constants.cs<"c",11987>();
      var10000[24] = (String)Constants.cs<"c",11988>();
      var10000[25] = (String)Constants.cs<"c",11989>();
      var10000[26] = (String)Constants.cs<"c",11990>();
      var10000[27] = (String)Constants.cs<"c",11991>();
      var10000[28] = (String)Constants.cs<"c",11992>();
      var10000[29] = (String)Constants.cs<"c",11993>();
      var10000[30] = (String)Constants.cs<"c",11994>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",11995>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",11996>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",20836>(), 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",11997>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",20837>(), 0L);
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
                     e[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",11998>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",11999>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12000>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",20838>(), 0L);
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
         if (var8 != 'v' && var8 != 198 && var8 != 'Y' && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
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
            .append((String)Constants.cs<"c",12001>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12002>()))
            .append((String)Constants.cs<"c",12003>())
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",12004>() + (String)Constants.cs<"c",12005>() + var1 + (String)Constants.cs<"c",12006>() + var2.toString(), var5
         );
      }
   }
}
