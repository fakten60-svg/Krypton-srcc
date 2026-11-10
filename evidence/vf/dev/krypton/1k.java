package dev.krypton;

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

public enum 1K {
   public static final 1K 8;
   public static final 1K 5;
   public static final 1K 3;
   public static final 1K 2;
   public static final 1K 1;
   public static final 1K 7;
   public final String 9;
   private final String 0;
   private static final 1K[] 6;
   private static final long a = dev.krypton.d.a(7098483486164226445L, 4436282779433580316L, MethodHandles.lookup().lookupClass()).a(232236332113449L);
   private static final long b;
   private static final Object[] c = new Object[17];
   private static final String[] d = new String[17];

   private _K/* $VF was: 1K*/(String var3, String var4) {
      this.0 = var3;
      this.9 = var4;
   }

   @Override
   public String toString() {
      long var1 = a ^ 71653648852211L;
      return a<"î">(this, -5772955243177894936L, var1);
   }

   private static 1K[] _/* $VF was: 8*/() {
      long var0 = a ^ 104885321943807L;
      1K[] var10000 = new 1K[(int)b];
      var10000[0] = a<"ñ">(-9084178720672418371L, var0);
      var10000[1] = a<"ñ">(-9084041106572744577L, var0);
      var10000[2] = a<"ñ">(-9084285002620405043L, var0);
      var10000[3] = a<"ñ">(-9083820817597523351L, var0);
      var10000[4] = a<"ñ">(-9084108535636025498L, var0);
      var10000[5] = a<"ñ">(-9083935187194704200L, var0);
      return var10000;
   }

   static {
      a.b804821ee8d998c32.a.init(1K.class, 61);
      long var14 = a ^ 101395443432015L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[17];
      int var11 = 0;
      String var10 = "¼-×\u0016\u0090Oªg\b\u0000QådM\u009b!P\b\u0012ê>z¹6\u001a\u0081\b²\u00ad à^èaI\u0010{£\u008céþ\u008d 2+\u0014\u008e\u0085\u0006?À\u0015\u0010\u008cÄ$XµO\u001e.\u000bð&×\u00968²#\bçóQ,\u0098Ö!u\b¼-×\u0016\u0090Oªg\bµO\u0099ÛÜ\u001eÜ\u0004\u0010\u008e\u008d\u0081ãNj\u009fGV\u0090ñ}lÇ\u0007-\u0010a\u0011É)\u0019\u00adÍ\u0085E%ÆÒ\u008e\b·³\b²\u00ad à^èaI\b#Öß\u0081)Û¡¿\u0010{£\u008céþ\u008d 2+\u0014\u008e\u0085\u0006?À\u0015\b\u0000QådM\u009b!P";
      int var12 = "¼-×\u0016\u0090Oªg\b\u0000QådM\u009b!P\b\u0012ê>z¹6\u001a\u0081\b²\u00ad à^èaI\u0010{£\u008céþ\u008d 2+\u0014\u008e\u0085\u0006?À\u0015\u0010\u008cÄ$XµO\u001e.\u000bð&×\u00968²#\bçóQ,\u0098Ö!u\b¼-×\u0016\u0090Oªg\bµO\u0099ÛÜ\u001eÜ\u0004\u0010\u008e\u008d\u0081ãNj\u009fGV\u0090ñ}lÇ\u0007-\u0010a\u0011É)\u0019\u00adÍ\u0085E%ÆÒ\u008e\b·³\b²\u00ad à^èaI\b#Öß\u0081)Û¡¿\u0010{£\u008céþ\u008d 2+\u0014\u008e\u0085\u0006?À\u0015\b\u0000QådM\u009b!P"
         .length();
      char var9 = '\b';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var10.substring(++var17, var17 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var26;
                  if ((var17 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 8116300417071285328L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     b = var30;
                     8 = new 1K(var5[13], null);
                     5 = new 1K(var5[12], var5[6]);
                     3 = new 1K(var5[7], var5[2]);
                     2 = new 1K(var5[10], var5[5]);
                     1 = new 1K(var5[14], var5[15]);
                     7 = new 1K(var5[3], var5[8]);
                     6 = a<"ç">(-1055966441920159044L, var14);
                     return;
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var5[var11++] = var26;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label37;
                  }

                  var10 = "K¾\u008cu§<ÔÅ\b#Öß\u0081)Û¡¿";
                  var12 = "K¾\u008cu§<ÔÅ\b#Öß\u0081)Û¡¿".length();
                  var9 = '\b';
                  var17 = -1;
            }

            var18 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 26;
               case 2 -> 38;
               case 3 -> 28;
               case 4 -> 3;
               case 5 -> 62;
               case 6 -> 39;
               case 7 -> 36;
               case 8 -> 51;
               case 9 -> 40;
               case 10 -> 60;
               case 11 -> 16;
               case 12 -> 35;
               case 13 -> 41;
               case 14 -> 12;
               case 15 -> 33;
               case 16 -> 54;
               case 17 -> 6;
               case 18 -> 19;
               case 19 -> 23;
               case 20 -> 10;
               case 21 -> 18;
               case 22 -> 43;
               case 23 -> 8;
               case 24 -> 11;
               case 25 -> 34;
               case 26 -> 46;
               case 27 -> 49;
               case 28 -> 15;
               case 29 -> 42;
               case 30 -> 0;
               case 31 -> 29;
               case 32 -> 9;
               case 33 -> 1;
               case 34 -> 37;
               case 35 -> 20;
               case 36 -> 31;
               case 37 -> 2;
               case 38 -> 25;
               case 39 -> 45;
               case 40 -> 48;
               case 41 -> 7;
               case 42 -> 61;
               case 43 -> 59;
               case 44 -> 56;
               case 45 -> 57;
               case 46 -> 13;
               case 47 -> 14;
               case 48 -> 47;
               case 49 -> 21;
               case 50 -> 4;
               case 51 -> 5;
               case 52 -> 53;
               case 53 -> 27;
               case 54 -> 50;
               case 55 -> 32;
               case 56 -> 58;
               case 57 -> 24;
               case 58 -> 63;
               case 59 -> 55;
               case 60 -> 22;
               case 61 -> 30;
               case 62 -> 44;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "'7\u001d'\u0003[:\"\u001ff\u0006\u0007r\u0019";
      c[1] = "Y/'8<\u0018R 6wA\u0000A'?>";
      c[2] = ",\\h:\fS'SyugQ3P";
      c[3] = "eXq\u00139pnW`\\TpnJt";
      c[4] = "\u0017yRQ\u000e\u0017'GOD\fV\"\u001b\u0007\u007fC";
      c[5] = "{x,z\u001bHKF1o\u0019\tN\u001ayTV";
      c[6] = "\u0015\u0011/wUx\u001e\u001e>84v\u0015\u0015:b";
      c[7] = "OA=0\u0001%\bB;p`a\u001fT}g'qv\nkx\u0001fM\nn;\u0019\u001f\u0006T>5\nzHUm\nYnK\na0\u001emMJ\u0000";
      c[8] = "u\u0012=\u00023\u0016p\u0003nrhpk\u001dmM:\u0015%\u001c>";
      c[9] = ".\nEG\u001bu+\u001b\u00167C\u0013.\nEG\u001bu+\u001b\u0016";
      c[10] = "\u0011\u0014gw]m\u0014\u00054\u0007\u0007\u000b\u0011\u0014gw]m\u0014\u00054";
      c[11] = "/\tE\u001f;W*\u0018\u0016oh1/\tE\u001f;W*\u0018\u0016";
      c[12] = "q*r\u0012oTt;!b32q*r\u0012oTt;!";
      c[13] = "\u0004w#9Z\u001f\u0001fpI\u0004y\u0004w#9Z\u001f\u0001fp";
      c[14] = "\u0013\u007f?W\u0017$\u0016nl'NB\u0013\u007f?W\u0017$\u0016nl";
      c[15] = "J\u001cn\t,\u0004O\r=yqb\u0018N\u007fIq\u001c\u0015Mn\u001a";
      c[16] = "\u0011UB>O3\u0014D\u0011N\u001cUC\u0007S~\u0012+N\u0004B-,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(468266641579089L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(468266641579089L, 0L);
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
                     c[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(468266641579089L, 0L);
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
         if (var8 != 238 && var8 != 'w' && var8 != 241 && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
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
         throw new RuntimeException("dev/krypton/1K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
