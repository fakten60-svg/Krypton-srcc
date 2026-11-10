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

public class 54 extends 5u {
   private static final 3N 4;
   private 4j 8;
   private static final long b = dev.krypton.d.a(3624391065387851888L, -5723999022256884503L, MethodHandles.lookup().lookupClass()).a(228453016384518L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long i;
   private static final long[] j;
   private static final Long[] k;
   private static final Map o;
   private static final Object[] p = new Object[63];
   private static final String[] q = new String[63];

   public _4/* $VF was: 54*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",21922>()) & (long)Constants.cl<"c",21923>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 7*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/54.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21924 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21925 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21926 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21927 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21928 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21929 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21930 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21931 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21932 ]
      // 032: land
      // 033: lstore 10
      // 035: pop2
      // 036: invokestatic dev/krypton/4b.4 ()Z
      // 039: istore 12
      // 03b: aload 0
      // 03c: iload 12
      // 03e: ifeq 065
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21933 ]
      // 044: lload 2
      // 045: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21934 ]
      // 04d: lload 2
      // 04e: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifnull 086
      // 056: goto 05d
      // 059: invokestatic dev/krypton/54.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05c: athrow
      // 05d: aload 0
      // 05e: goto 065
      // 061: invokestatic dev/krypton/54.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 064: athrow
      // 065: iload 12
      // 067: ifeq 112
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21935 ]
      // 06d: lload 2
      // 06e: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21936 ]
      // 076: lload 2
      // 077: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifnonnull 111
      // 07f: goto 086
      // 082: invokestatic dev/krypton/54.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 085: athrow
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21937 ]
      // 089: lload 2
      // 08a: invokedynamic h (JJ)Ldev/krypton/3N; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: lload 6
      // 091: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2433 ]
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21938 ]
      // 096: lload 2
      // 097: lxor
      // 098: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/54.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: bipush 2
      // 09e: anewarray 132
      // 0a1: dup_x1
      // 0a2: swap
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21939 ]
      // 0b2: lload 2
      // 0b3: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21940 ]
      // 0bb: lload 2
      // 0bc: invokedynamic h (JJ)Ldev/krypton/3N; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2434 ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21941 ]
      // 0c6: lload 2
      // 0c7: lxor
      // 0c8: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/54.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: lload 8
      // 0cf: bipush 2
      // 0d0: anewarray 132
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 0
      // 0df: swap
      // 0e0: aastore
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21942 ]
      // 0e4: lload 2
      // 0e5: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21943 ]
      // 0ed: lload 2
      // 0ee: invokedynamic h (JJ)Ldev/krypton/3N; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: lload 4
      // 0f5: bipush 2
      // 0f6: anewarray 132
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21944 ]
      // 10a: lload 2
      // 10b: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: return
      // 111: aload 0
      // 112: lload 10
      // 114: bipush 1
      // 115: anewarray 132
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21945 ]
      // 124: lload 2
      // 125: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: astore 13
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21946 ]
      // 12f: lload 2
      // 130: invokedynamic h (JJ)Ldev/krypton/3N; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: lload 6
      // 137: aload 13
      // 139: bipush 2
      // 13a: anewarray 132
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 1
      // 140: swap
      // 141: aastore
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21947 ]
      // 14e: lload 2
      // 14f: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21948 ]
      // 157: lload 2
      // 158: invokedynamic h (JJ)Ldev/krypton/3N; bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: lload 4
      // 15f: bipush 2
      // 160: anewarray 132
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 1
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: bipush 0
      // 16f: swap
      // 170: aastore
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21949 ]
      // 174: lload 2
      // 175: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/54.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: goto 17f
      // 17d: astore 13
      // 17f: return
   }

   private String _/* $VF was: 6*/(Object[] var1) {
      return "KRYPTON+";
   }

   static {
      a.b804821ee8d998c32.a.init(54.class, 164);
      b();
      long var16 = b ^ 74025241344692L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[11];
      int var23 = 0;
      String var22 = "9R\u0097/Øab\u0085\u0095]¸\u0010mqNúÓ\u009eG¼\u0000aiO\u0098üñ\u007fßA]û:½ër_ü±\u0094(°\u0000\u0089\u0019¦wK`Ä\u0013mià)e\u0006\u009e\u000eÃ\u008b\u0086\u0090\u009d°ÄMã¹º-Áëª\u009aZ\u0010óY?~\u0010 ,ð\u009fb\bïW\u0012ÃN\u008dz¾.? vYJIò\u009b\u0012Æù÷\"\u0093â\fNÁ\u0090\u0003ªþ3\u008bV¯}N?¹ÐÎ\rz8\u0088\u0086\u009f\u0088\u0019÷\u0012ëµ#\u0091\u0081Æ\u0083@1\b\u008dÞÓÓ\u0000TAõöÆyU\u0095gä\u008d2±I»ì\u0004¬³Çk%\u00076$VK\u0012!Í?$¶\u0083@\u009eEL\u0085\tXVÁ\u0013²\nTáN+\u000b\u000bîù6Ô´¢!=é·DE)\u0003 ËsD\u0013ë\u0003¯úá8¥j\u0085Õ\u0084Nì\u00adñÙ\u000e*Ð<F [¾æ\u0013\u0011¥8>®â?ÑB\u0086\u0098á4¿^Å\u0089Øu°#\u0004ùß^\u0016Â¯¶\u000bº'\u0090~Ä\u0019Ñ\u0004¾îìK»ãËÂ\u008bQÖ-'\u0003=«¯\u0019]4\u0012(óÆËÎL´N\u0085pLð\u0080äu3\"iLË\u009c÷¥Ï¥Ñ$ºÁtÌøîø\u0094ù\u0012\u0093½¯\u0082\u0018\u009f!ª\u008a[<Ó`¬\u0098}í\u0019£\u008esÖbÉ\u0083YãÝ\u001c";
      int var24 = "9R\u0097/Øab\u0085\u0095]¸\u0010mqNúÓ\u009eG¼\u0000aiO\u0098üñ\u007fßA]û:½ër_ü±\u0094(°\u0000\u0089\u0019¦wK`Ä\u0013mià)e\u0006\u009e\u000eÃ\u008b\u0086\u0090\u009d°ÄMã¹º-Áëª\u009aZ\u0010óY?~\u0010 ,ð\u009fb\bïW\u0012ÃN\u008dz¾.? vYJIò\u009b\u0012Æù÷\"\u0093â\fNÁ\u0090\u0003ªþ3\u008bV¯}N?¹ÐÎ\rz8\u0088\u0086\u009f\u0088\u0019÷\u0012ëµ#\u0091\u0081Æ\u0083@1\b\u008dÞÓÓ\u0000TAõöÆyU\u0095gä\u008d2±I»ì\u0004¬³Çk%\u00076$VK\u0012!Í?$¶\u0083@\u009eEL\u0085\tXVÁ\u0013²\nTáN+\u000b\u000bîù6Ô´¢!=é·DE)\u0003 ËsD\u0013ë\u0003¯úá8¥j\u0085Õ\u0084Nì\u00adñÙ\u000e*Ð<F [¾æ\u0013\u0011¥8>®â?ÑB\u0086\u0098á4¿^Å\u0089Øu°#\u0004ùß^\u0016Â¯¶\u000bº'\u0090~Ä\u0019Ñ\u0004¾îìK»ãËÂ\u008bQÖ-'\u0003=«¯\u0019]4\u0012(óÆËÎL´N\u0085pLð\u0080äu3\"iLË\u009c÷¥Ï¥Ñ$ºÁtÌøîø\u0094ù\u0012\u0093½¯\u0082\u0018\u009f!ª\u008a[<Ó`¬\u0098}í\u0019£\u008esÖbÉ\u0083YãÝ\u001c"
         .length();
      char var21 = '(';
      int var28 = -1;

      label57:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     c = var25;
                     d = new String[11];
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var13 = 5347689840493343957L;
                     byte[] var15 = var11.doFinal(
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
                     long var44 = (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L;
                     var10001 = (byte)-1;
                     i = var44;
                     o = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0089«\u0080ÒÓ\u0089ø|\u008eOs\u0002\u001e@\u0006\u0006";
                     int var5 = "\u0089«\u0080ÒÓ\u0089ø|\u008eOs\u0002\u001e@\u0006\u0006".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var48 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     j = var6;
                     k = new Long[2];
                     4 = new 3N();
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label57;
                  }

                  var22 = "\rf\u0095nü\u008dAú\"G\u0084U~\u0095ÎE\u0010ÓãÚÀÆáÐXÙ\u001eæ²·ÆÄÌ";
                  var24 = "\rf\u0095nü\u008dAú\"G\u0084U~\u0095ÎE\u0010ÓãÚÀÆáÐXÙ\u001eæ²·ÆÄÌ".length();
                  var21 = 16;
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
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
         if ((var5 = (int)Constants.ci<"c",2437>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",21965>()) ^ (int)Constants.ci<"c",2438>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",12791>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12792>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",12793>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",12794>());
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
            (String)Constants.cs<"c",12795>() + (String)Constants.cs<"c",12796>() + var1 + (String)Constants.cs<"c",12797>() + var2.toString(), var5
         );
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",21966>()) ^ (int)Constants.ci<"c",2439>();
      if (k[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])o.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",12798>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12799>()),
                  new IvParameterSpec(new byte[8])
               };
               o.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",12800>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",21967>()) << 56
            | (var10[1] & (long)Constants.cl<"c",21968>()) << 48
            | (var10[2] & (long)Constants.cl<"c",21969>()) << 40
            | (var10[3] & (long)Constants.cl<"c",21970>()) << 32
            | (var10[4] & (long)Constants.cl<"c",21971>()) << 24
            | (var10[5] & (long)Constants.cl<"c",21972>()) << 16
            | (var10[6] & (long)Constants.cl<"c",21973>()) << 8
            | var10[7] & (long)Constants.cl<"c",21974>();
         k[var3] = var15;
      }

      return k[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
            (String)Constants.cs<"c",12801>() + (String)Constants.cs<"c",12802>() + var1 + (String)Constants.cs<"c",12803>() + var2.toString(), var5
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
               case 0 -> 31;
               case 1 -> 13;
               case 2 -> 59;
               case 3 -> 49;
               case 4 -> 12;
               case 5 -> 53;
               case 6 -> 55;
               case 7 -> 62;
               case 8 -> 36;
               case 9 -> 24;
               case 10 -> 26;
               case 11 -> 33;
               case 12 -> 34;
               case 13 -> 41;
               case 14 -> 4;
               case 15 -> 27;
               case 16 -> 50;
               case 17 -> 23;
               case 18 -> 37;
               case 19 -> 21;
               case 20 -> 60;
               case 21 -> 38;
               case 22 -> 11;
               case 23 -> 0;
               case 24 -> 51;
               case 25 -> 54;
               case 26 -> 42;
               case 27 -> 8;
               case 28 -> 43;
               case 29 -> 29;
               case 30 -> 16;
               case 31 -> 45;
               case 32 -> 46;
               case 33 -> 63;
               case 34 -> 20;
               case 35 -> 14;
               case 36 -> 1;
               case 37 -> 10;
               case 38 -> 32;
               case 39 -> 18;
               case 40 -> 19;
               case 41 -> 35;
               case 42 -> 61;
               case 43 -> 56;
               case 44 -> 6;
               case 45 -> 22;
               case 46 -> 30;
               case 47 -> 57;
               case 48 -> 48;
               case 49 -> 39;
               case 50 -> 28;
               case 51 -> 58;
               case 52 -> 17;
               case 53 -> 7;
               case 54 -> 40;
               case 55 -> 3;
               case 56 -> 44;
               case 57 -> 25;
               case 58 -> 15;
               case 59 -> 5;
               case 60 -> 9;
               case 61 -> 47;
               case 62 -> 2;
               default -> 52;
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
      p[0] = (String)Constants.cs<"c",12804>();
      var10000[1] = (String)Constants.cs<"c",12805>();
      var10000[2] = (String)Constants.cs<"c",12806>();
      var10000[3] = (String)Constants.cs<"c",12807>();
      var10000[4] = void.class;
      q[4] = (String)Constants.cs<"c",12808>();
      var10000[5] = (String)Constants.cs<"c",12809>();
      var10000[6] = (String)Constants.cs<"c",12810>();
      var10000[7] = (String)Constants.cs<"c",12811>();
      var10000[8] = (String)Constants.cs<"c",12812>();
      var10000[9] = (String)Constants.cs<"c",12813>();
      var10000[10] = (String)Constants.cs<"c",12814>();
      var10000[11] = (String)Constants.cs<"c",12815>();
      var10000[12] = (String)Constants.cs<"c",12816>();
      var10000[13] = (String)Constants.cs<"c",12817>();
      var10000[14] = (String)Constants.cs<"c",12818>();
      var10000[15] = (String)Constants.cs<"c",12819>();
      var10000[16] = (String)Constants.cs<"c",12820>();
      var10000[17] = long.class;
      q[17] = (String)Constants.cs<"c",12821>();
      var10000[18] = (String)Constants.cs<"c",12822>();
      var10000[19] = (String)Constants.cs<"c",12823>();
      var10000[20] = boolean.class;
      q[20] = (String)Constants.cs<"c",12824>();
      var10000[21] = (String)Constants.cs<"c",12825>();
      var10000[22] = (String)Constants.cs<"c",12826>();
      var10000[23] = (String)Constants.cs<"c",12827>();
      var10000[24] = (String)Constants.cs<"c",12828>();
      var10000[25] = (String)Constants.cs<"c",12829>();
      var10000[26] = (String)Constants.cs<"c",12830>();
      var10000[27] = (String)Constants.cs<"c",12831>();
      var10000[28] = (String)Constants.cs<"c",12832>();
      var10000[29] = (String)Constants.cs<"c",12833>();
      var10000[30] = (String)Constants.cs<"c",12834>();
      var10000[31] = (String)Constants.cs<"c",12835>();
      var10000[32] = (String)Constants.cs<"c",12836>();
      var10000[33] = (String)Constants.cs<"c",12837>();
      var10000[34] = (String)Constants.cs<"c",12838>();
      var10000[35] = (String)Constants.cs<"c",12839>();
      var10000[36] = (String)Constants.cs<"c",12840>();
      var10000[37] = (String)Constants.cs<"c",12841>();
      var10000[38] = (String)Constants.cs<"c",12842>();
      var10000[39] = (String)Constants.cs<"c",12843>();
      var10000[40] = (String)Constants.cs<"c",12844>();
      var10000[41] = (String)Constants.cs<"c",12845>();
      var10000[42] = (String)Constants.cs<"c",12846>();
      var10000[43] = (String)Constants.cs<"c",12847>();
      var10000[44] = (String)Constants.cs<"c",12848>();
      var10000[45] = (String)Constants.cs<"c",12849>();
      var10000[46] = (String)Constants.cs<"c",12850>();
      var10000[47] = (String)Constants.cs<"c",12851>();
      var10000[48] = (String)Constants.cs<"c",12852>();
      var10000[49] = (String)Constants.cs<"c",12853>();
      var10000[50] = (String)Constants.cs<"c",12854>();
      var10000[51] = (String)Constants.cs<"c",12855>();
      var10000[52] = (String)Constants.cs<"c",12856>();
      var10000[53] = (String)Constants.cs<"c",12857>();
      var10000[54] = (String)Constants.cs<"c",12858>();
      var10000[55] = (String)Constants.cs<"c",12859>();
      var10000[56] = (String)Constants.cs<"c",12860>();
      var10000[57] = (String)Constants.cs<"c",12861>();
      var10000[58] = (String)Constants.cs<"c",12862>();
      var10000[59] = (String)Constants.cs<"c",12863>();
      var10000[60] = (String)Constants.cs<"c",12864>();
      var10000[61] = (String)Constants.cs<"c",12865>();
      var10000[62] = (String)Constants.cs<"c",12866>();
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

            if (var12.getName().equals((String)Constants.cs<"c",12867>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12868>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",21975>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12869>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21976>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12870>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12871>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12872>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21977>(), 0L);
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
         if (var8 != 216 && var8 != 209 && var8 != 'h' && var8 != 162) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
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
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12873>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12874>()))
            .append((String)Constants.cs<"c",12875>())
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
            (String)Constants.cs<"c",12876>() + (String)Constants.cs<"c",12877>() + var1 + (String)Constants.cs<"c",12878>() + var2.toString(), var5
         );
      }
   }
}
