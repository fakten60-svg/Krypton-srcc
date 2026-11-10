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

public class 9T {
   private final String 1;
   private String 4;
   private String 0C;
   private String 0K;
   private String 05;
   private String 0H;
   private boolean 0W;
   private boolean 8;
   private boolean 5;
   private boolean 7;
   private int 2;
   private String 0;
   private double 0k;
   private Runnable 6;
   private Runnable 3;
   private 7k 9;
   private static final long a = dev.krypton.d.a(8082426610279178144L, -8405158916360922714L, MethodHandles.lookup().lookupClass()).a(187047807183381L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[24];
   private static final String[] i = new String[24];

   protected _T/* $VF was: 9T*/(long var1, String var3) {
      var1 = a ^ var1;
      super();
      c<"Æ">(this, (String)Constants.cs<"c",29357>(), (long)Constants.cl<"c",47547>(), var1);
      c<"Æ">(this, a<"f">((int)Constants.ci<"c",5583>(), (long)Constants.cl<"c",47548>() ^ var1), (long)Constants.cl<"c",47549>(), var1);
      c<"Æ">(this, a<"f">((int)Constants.ci<"c",5584>(), (long)Constants.cl<"c",47550>() ^ var1), (long)Constants.cl<"c",47551>(), var1);
      c<"Æ">(this, (String)Constants.cs<"c",29358>(), (long)Constants.cl<"c",47552>(), var1);
      c<"Æ">(this, b<"k">((int)Constants.ci<"c",5585>(), (long)Constants.cl<"c",47553>() ^ var1), (long)Constants.cl<"c",47554>(), var1);
      c<"Æ">(this, (String)Constants.cs<"c",29359>(), (long)Constants.cl<"c",47555>(), var1);
      c<"Æ">(this, (double)Constants.cd<"c",2672>(), (long)Constants.cl<"c",47556>(), var1);
      this.1 = var3;
   }

   protected 9T _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      c<"Æ">(this, (String)var1[1], (long)Constants.cl<"c",47557>(), var3);
      return this;
   }

   protected 9T _/* $VF was: 3*/(Object[] var1) {
      int var3 = (Integer)var1[2];
      int var4 = (Integer)var1[0];
      long var6 = ((long)var4 << 32 | (long)var3 << 32 >>> 32) ^ a;
      c<"Æ">(this, (String)var1[1], (long)Constants.cl<"c",47558>(), var6);
      c<"Æ">(this, (String)var1[3], (long)Constants.cl<"c",47559>(), var6);
      return this;
   }

   protected 9T _/* $VF was: 5*/(Object[] var1) {
      int var2 = (Integer)var1[2];
      int var3 = (Integer)var1[0];
      int var4 = (Integer)var1[1];
      long var5 = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      c<"Æ">(this, (boolean)b<"k">((int)Constants.ci<"c",5586>(), (long)Constants.cl<"c",47560>() ^ var5), (long)Constants.cl<"c",47561>(), var5);
      return this;
   }

   protected 9T _/* $VF was: 1*/(Object[] var1) {
      String var3 = (String)var1[1];
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      int var7 = 1Z.5();

      9T var10000;
      String var10001;
      label22: {
         label21: {
            try {
               c<"Æ">(this, (boolean)b<"k">((int)Constants.ci<"c",5587>(), (long)Constants.cl<"c",47562>() ^ var4), (long)Constants.cl<"c",47563>(), var4);
               var10000 = this;
               var10001 = var3;
               if (var7 == 0) {
                  break label22;
               }

               if (var3 == null) {
                  break label21;
               }
            } catch (2Q var8) {
               throw a(var8);
            }

            var10001 = var3;
            break label22;
         }

         var10001 = (String)Constants.cs<"c",29360>();
      }

      c<"Æ">(var10000, var10001, (long)Constants.cl<"c",47564>(), var4);
      c<"Æ">(this, (String)var1[2], (long)Constants.cl<"c",47565>(), var4);
      c<"Æ">(this, (Integer)var1[3], (long)Constants.cl<"c",47566>(), var4);
      return this;
   }

   protected 9T _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      c<"Æ">(this, (boolean)b<"k">((int)Constants.ci<"c",5588>(), (long)Constants.cl<"c",47567>() ^ var2), (long)Constants.cl<"c",47568>(), var2);
      return this;
   }

   protected 9T _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      c<"Æ">(this, (boolean)b<"k">((int)Constants.ci<"c",5589>(), (long)Constants.cl<"c",47569>() ^ var2), (long)Constants.cl<"c",47570>(), var2);
      c<"Æ">(this, b<"k">((int)Constants.ci<"c",5590>(), (long)Constants.cl<"c",47571>() ^ var2), (long)Constants.cl<"c",47572>(), var2);
      c<"Æ">(this, (double)Constants.cd<"c",2673>(), (long)Constants.cl<"c",47573>(), var2);
      return this;
   }

   protected 9T _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      c<"Æ">(this, (String)var1[0], (long)Constants.cl<"c",47574>(), var2);
      c<"Æ">(this, (double)Constants.cd<"c",2674>(), (long)Constants.cl<"c",47575>(), var2);
      return this;
   }

   protected 9T _/* $VF was: 2*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      c<"Æ">(this, (7k)var1[0], (long)Constants.cl<"c",47576>(), var3);
      c<"Æ">(this, (Double)var1[2], (long)Constants.cl<"c",47577>(), var3);
      return this;
   }

   protected 9T _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      c<"Æ">(this, (Runnable)var1[0], (long)Constants.cl<"c",47578>(), var2);
      return this;
   }

   protected 9T _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      c<"Æ">(this, (Runnable)var1[1], (long)Constants.cl<"c",47579>(), var3);
      return this;
   }

   protected String _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"W">(this, (long)Constants.cl<"c",47580>(), var2);
   }

   static {
      a();
      long var11 = a ^ 33023336727069L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "ì`\u0085\u0090)U®\u009f¯\u00192ÝØ\u008c_c\u0010ø[»÷nÙ1XÄåÅ\u0087+\u009e£²";
      int var19 = "ì`\u0085\u0090)U®\u009f¯\u00192ÝØ\u008c_c\u0010ø[»÷nÙ1XÄåÅ\u0087+\u009e£²".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new String[2];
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
            String var4 = "\u00965<5\u008b\u0089ùì«)\"ÃÍAç\u0007";
            int var5 = "\u00965<5\u008b\u0089ùì«)\"ÃÍAç\u0007".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[4];
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "X\u009cÔ´ù·\u0080ò\u0004s\rèðèj5";
                        var5 = "X\u009cÔ´ù·\u0080ò\u0004s\rèðèj5".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
         if ((var5 = (int)Constants.ci<"c",5591>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",47581>()) ^ (int)Constants.ci<"c",5592>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",29361>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29362>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",29363>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",29364>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
            (String)Constants.cs<"c",29365>() + (String)Constants.cs<"c",29366>() + var1 + (String)Constants.cs<"c",29367>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",47582>()) ^ (int)Constants.ci<"c",5593>();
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
                  Cipher.getInstance((String)Constants.cs<"c",29368>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29369>()),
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
            throw new RuntimeException((String)Constants.cs<"c",29370>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5594>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5595>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5596>()) << 8
            | var10[7] & (int)Constants.ci<"c",5597>();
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
            (String)Constants.cs<"c",29371>() + (String)Constants.cs<"c",29372>() + var1 + (String)Constants.cs<"c",29373>() + var2.toString(), var5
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
               case 0 -> 16;
               case 1 -> 63;
               case 2 -> 24;
               case 3 -> 50;
               case 4 -> 26;
               case 5 -> 43;
               case 6 -> 39;
               case 7 -> 21;
               case 8 -> 61;
               case 9 -> 8;
               case 10 -> 54;
               case 11 -> 17;
               case 12 -> 13;
               case 13 -> 10;
               case 14 -> 28;
               case 15 -> 46;
               case 16 -> 59;
               case 17 -> 31;
               case 18 -> 44;
               case 19 -> 5;
               case 20 -> 56;
               case 21 -> 34;
               case 22 -> 53;
               case 23 -> 3;
               case 24 -> 60;
               case 25 -> 38;
               case 26 -> 32;
               case 27 -> 47;
               case 28 -> 30;
               case 29 -> 7;
               case 30 -> 0;
               case 31 -> 57;
               case 32 -> 14;
               case 33 -> 6;
               case 34 -> 37;
               case 35 -> 11;
               case 36 -> 52;
               case 37 -> 58;
               case 38 -> 62;
               case 39 -> 35;
               case 40 -> 48;
               case 41 -> 51;
               case 42 -> 20;
               case 43 -> 45;
               case 44 -> 18;
               case 45 -> 15;
               case 46 -> 33;
               case 47 -> 4;
               case 48 -> 55;
               case 49 -> 49;
               case 50 -> 22;
               case 51 -> 1;
               case 52 -> 2;
               case 53 -> 12;
               case 54 -> 9;
               case 55 -> 19;
               case 56 -> 36;
               case 57 -> 27;
               case 58 -> 23;
               case 59 -> 40;
               case 60 -> 25;
               case 61 -> 41;
               case 62 -> 29;
               default -> 42;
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
      h[0] = (String)Constants.cs<"c",29374>();
      var10000[1] = (String)Constants.cs<"c",29375>();
      var10000[2] = (String)Constants.cs<"c",29376>();
      var10000[3] = double.class;
      i[3] = (String)Constants.cs<"c",29377>();
      var10000[4] = int.class;
      i[4] = (String)Constants.cs<"c",29378>();
      var10000[5] = boolean.class;
      i[5] = (String)Constants.cs<"c",29379>();
      var10000[6] = (String)Constants.cs<"c",29380>();
      var10000[7] = (String)Constants.cs<"c",29381>();
      var10000[8] = (String)Constants.cs<"c",29382>();
      var10000[9] = (String)Constants.cs<"c",29383>();
      var10000[10] = (String)Constants.cs<"c",29384>();
      var10000[11] = (String)Constants.cs<"c",29385>();
      var10000[12] = (String)Constants.cs<"c",29386>();
      var10000[13] = (String)Constants.cs<"c",29387>();
      var10000[14] = (String)Constants.cs<"c",29388>();
      var10000[15] = (String)Constants.cs<"c",29389>();
      var10000[16] = (String)Constants.cs<"c",29390>();
      var10000[17] = (String)Constants.cs<"c",29391>();
      var10000[18] = (String)Constants.cs<"c",29392>();
      var10000[19] = (String)Constants.cs<"c",29393>();
      var10000[20] = (String)Constants.cs<"c",29394>();
      var10000[21] = (String)Constants.cs<"c",29395>();
      var10000[22] = (String)Constants.cs<"c",29396>();
      var10000[23] = (String)Constants.cs<"c",29397>();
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

            if (var12.getName().equals((String)Constants.cs<"c",29398>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29399>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47583>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29400>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47584>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29401>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29402>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29403>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47585>(), 0L);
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
         if (var8 != 'W' && var8 != 198 && var8 != 254 && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29404>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29405>()))
            .append((String)Constants.cs<"c",29406>())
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
            (String)Constants.cs<"c",29407>() + (String)Constants.cs<"c",29408>() + var1 + (String)Constants.cs<"c",29409>() + var2.toString(), var5
         );
      }
   }
}
