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
import net.minecraft.class_1799;

public enum 57 {
   public static final 57 4;
   public static final 57 8;
   public static final 57 9;
   final String 2;
   final String 3;
   final class_1799 7;
   private static final 57[] 6;
   private static final long a = d.a(-9114835156986266958L, 6609495761534490447L, MethodHandles.lookup().lookupClass()).a(96915547624239L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   private _7/* $VF was: 57*/(String var3, String var4, class_1799 var5) {
      this.2 = var3;
      this.3 = var4;
      this.7 = var5;
   }

   private static 57[] _/* $VF was: 4*/() {
      long var0 = a ^ (long)Constants.cl<"c",22134>();
      return new 57[]{
         a<"K">((long)Constants.cl<"c",22135>(), var0), a<"K">((long)Constants.cl<"c",22136>(), var0), a<"K">((long)Constants.cl<"c",22137>(), var0)
      };
   }

   static {
      a.b804821ee8d998c32.a.init(57.class, 176);
      long var9 = a ^ 55704868047503L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[9];
      int var6 = 0;
      String var5 = " Õ\u001bÒ *}S\u000f³\u001f\u0087\u0006}\u0097\u0081\u0010(×t¸÷óh½T\u0083ß\u0082»ò[\f\u0010¨4A\u009dâ\u0002´>\bS¥Xr²ü\u001a\b \u00990\u0088æ`\u0085i\b¿¢\u0094É£²õM\u0010ò?n\u0019Ý!\u0094º\u001dò\u0085®O\u009fá\u0002\bÀAé\u0006VýW¯";
      int var7 = " Õ\u001bÒ *}S\u000f³\u001f\u0087\u0006}\u0097\u0081\u0010(×t¸÷óh½T\u0083ß\u0082»ò[\f\u0010¨4A\u009dâ\u0002´>\bS¥Xr²ü\u001a\b \u00990\u0088æ`\u0085i\b¿¢\u0094É£²õM\u0010ò?n\u0019Ý!\u0094º\u001dò\u0085®O\u009fá\u0002\bÀAé\u0006VýW¯"
         .length();
      char var4 = 16;
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     4 = new 57(var0[8], var0[5], new class_1799(a<"K">(-7833065837676951964L, var9)));
                     8 = new 57(var0[6], var0[1], new class_1799(a<"K">(-7833244738235054373L, var9)));
                     9 = new 57(var0[2], var0[0], new class_1799(a<"K">(-7833184603302965024L, var9)));
                     6 = a<"ô">(-7832960762311939760L, var9);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "yî´Kp\u001b\u008f\u009f\u0010\u0086>=ÆAí\u0018à,\u008e?_Þ\u000e\b-";
                  var7 = "yî´Kp\u001b\u008f\u009f\u0010\u0086>=ÆAí\u0018à,\u008e?_Þ\u000e\b-".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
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
         if ((var5 = (int)Constants.ci<"c",2455>() & var0[var4]) < 192) {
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
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 58;
               case 2 -> 33;
               case 3 -> 23;
               case 4 -> 49;
               case 5 -> 37;
               case 6 -> 57;
               case 7 -> 36;
               case 8 -> 32;
               case 9 -> 61;
               case 10 -> 56;
               case 11 -> 50;
               case 12 -> 29;
               case 13 -> 7;
               case 14 -> 39;
               case 15 -> 5;
               case 16 -> 45;
               case 17 -> 42;
               case 18 -> 22;
               case 19 -> 43;
               case 20 -> 28;
               case 21 -> 26;
               case 22 -> 9;
               case 23 -> 41;
               case 24 -> 13;
               case 25 -> 35;
               case 26 -> 47;
               case 27 -> 52;
               case 28 -> 8;
               case 29 -> 4;
               case 30 -> 48;
               case 31 -> 62;
               case 32 -> 53;
               case 33 -> 24;
               case 34 -> 1;
               case 35 -> 60;
               case 36 -> 63;
               case 37 -> 54;
               case 38 -> 21;
               case 39 -> 20;
               case 40 -> 6;
               case 41 -> 59;
               case 42 -> 19;
               case 43 -> 27;
               case 44 -> 30;
               case 45 -> 14;
               case 46 -> 31;
               case 47 -> 10;
               case 48 -> 17;
               case 49 -> 18;
               case 50 -> 3;
               case 51 -> 40;
               case 52 -> 46;
               case 53 -> 16;
               case 54 -> 0;
               case 55 -> 34;
               case 56 -> 12;
               case 57 -> 44;
               case 58 -> 11;
               case 59 -> 2;
               case 60 -> 15;
               case 61 -> 51;
               case 62 -> 55;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",12987>();
      var10000[1] = (String)Constants.cs<"c",12988>();
      var10000[2] = (String)Constants.cs<"c",12989>();
      var10000[3] = (String)Constants.cs<"c",12990>();
      var10000[4] = (String)Constants.cs<"c",12991>();
      var10000[5] = (String)Constants.cs<"c",12992>();
      var10000[6] = (String)Constants.cs<"c",12993>();
      var10000[7] = (String)Constants.cs<"c",12994>();
      var10000[8] = (String)Constants.cs<"c",12995>();
      var10000[9] = (String)Constants.cs<"c",12996>();
      var10000[10] = (String)Constants.cs<"c",12997>();
      var10000[11] = (String)Constants.cs<"c",12998>();
      var10000[12] = (String)Constants.cs<"c",12999>();
      var10000[13] = (String)Constants.cs<"c",13000>();
      var10000[14] = (String)Constants.cs<"c",13001>();
      var10000[15] = (String)Constants.cs<"c",13002>();
      var10000[16] = (String)Constants.cs<"c",13003>();
      var10000[17] = (String)Constants.cs<"c",13004>();
   }

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",13005>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13006>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",22138>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13007>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",22139>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13008>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13009>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13010>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",22140>(), 0L);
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
         if (var8 != 220 && var8 != 163 && var8 != 'K' && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13011>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13012>()))
            .append((String)Constants.cs<"c",13013>())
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
            (String)Constants.cs<"c",13014>() + (String)Constants.cs<"c",13015>() + var1 + (String)Constants.cs<"c",13016>() + var2.toString(), var5
         );
      }
   }
}
