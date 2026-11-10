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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 7E extends 7z {
   private final 9h 0;
   private static final long b = dev.krypton.d.a(4104793708776402289L, -75944423697293314L, MethodHandles.lookup().lookupClass()).a(81116307597591L);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h = new HashMap(13);
   private static final Object[] l = new Object[40];
   private static final String[] m = new String[40];

   public _E/* $VF was: 7E*/(long var1, int var3, int var4, int var5, int var6, 9h var7, 56 var8) {
      var1 = b ^ var1;
      long var9 = (var1 ^ (long)Constants.cl<"c",43095>()) & (long)Constants.cl<"c",43096>();
      long var11 = (var1 ^ (long)Constants.cl<"c",43097>()) & (long)Constants.cl<"c",43098>();
      super(var3, var4, var5, var11, var8);
      this.0 = var7;
      d<"p">(this, new Object[]{var9}, (long)Constants.cl<"c",43099>(), var1);
   }

   @Override
   protected void _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",43100>()) & (long)Constants.cl<"c",43101>();
      long var6 = (var2 ^ (long)Constants.cl<"c",43102>()) & (long)Constants.cl<"c",43103>();
      long var8 = (var2 ^ (long)Constants.cl<"c",43104>()) & (long)Constants.cl<"c",43105>();
      long var10 = (var2 ^ (long)Constants.cl<"c",43106>()) & (long)Constants.cl<"c",43107>();
      int var13 = d<"b">((long)Constants.cl<"c",43108>(), var2)[0];
      0Z[] var10000 = 5S.5();
      ArrayList var14 = new ArrayList(
         d<"p">(
            d<"p">(d<"b">((long)Constants.cl<"c",43109>(), var2), new Object[]{var6}, (long)Constants.cl<"c",43110>(), var2),
            new Object[]{d<"þ">(this, (long)Constants.cl<"c",43111>(), var2), var4},
            (long)Constants.cl<"c",43112>(),
            var2
         )
      );
      0Z[] var12 = var10000;
      Iterator var15 = d<"p">(var14, (long)Constants.cl<"c",43113>(), var2);

      while (d<"p">(var15, (long)Constants.cl<"c",43114>(), var2)) {
         5u var16 = (5u)d<"p">(var15, (long)Constants.cl<"c",43115>(), var2);
         5M var17 = new 5M(var10, this, var16, var13);
         Object[] var10005 = new Object[]{null, true};
         var10005[0] = var8;
         d<"p">(var17, var10005, (long)Constants.cl<"c",43116>(), var2);
         d<"p">(d<"þ">(this, (long)Constants.cl<"c",43117>(), var2), var17, (long)Constants.cl<"c",43118>(), var2);
         var13 += d<"b">((long)Constants.cl<"c",43119>(), var2)[0];
         if (var12 != null) {
            break;
         }
      }
   }

   @Override
   protected void _F/* $VF was: 6F*/(Object[] var1) {
      long var2 = (Long)var1[3];
      3h var4 = (3h)var1[0];
      long var5 = (var2 ^ (long)Constants.cl<"c",43120>()) & (long)Constants.cl<"c",43121>();
      long var7 = (var2 ^ (long)Constants.cl<"c",43122>()) & (long)Constants.cl<"c",43123>();
      String var10003 = d<"þ">(d<"þ">(this, (long)Constants.cl<"c",43124>(), var2), (long)Constants.cl<"c",43125>(), var2);
      String var10004 = d<"þ">(d<"þ">(this, (long)Constants.cl<"c",43126>(), var2), (long)Constants.cl<"c",43127>(), var2);
      int var10005 = b<"c">((int)Constants.ci<"c",5112>(), (long)Constants.cl<"c",43128>() ^ var2);
      Object[] var10009 = new Object[]{null, null, d<"p">(d<"þ">(this, (long)Constants.cl<"c",43129>(), var2), (long)Constants.cl<"c",43130>(), var2)};
      var10009[1] = var5;
      var10009[0] = var10005;
      d<"p">(this, new Object[]{var4, var7, var10003, var10004, d<"ÿ">(var10009, (long)Constants.cl<"c",43131>(), var2)}, (long)Constants.cl<"c",43132>(), var2);
   }

   @Override
   public 2l _/* $VF was: 9*/(Object[] var1) {
      int var2 = (Integer)var1[1];
      long var3 = (Long)var1[0];
      long var5 = (var3 ^ (long)Constants.cl<"c",43133>()) & (long)Constants.cl<"c",43134>();
      int var10000 = b<"c">((int)Constants.ci<"c",5113>(), (long)Constants.cl<"c",43135>() ^ var3);
      Object[] var10004 = new Object[]{null, null, var2};
      var10004[1] = var5;
      var10004[0] = var10000;
      return d<"ÿ">(var10004, (long)Constants.cl<"c",43136>(), var3);
   }

   @Override
   public int _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return d<"b">((long)Constants.cl<"c",43137>(), var2)[0];
   }

   @Override
   protected int _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return d<"b">((long)Constants.cl<"c",43138>(), var2)[0];
   }

   public 9h _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return d<"þ">(this, (long)Constants.cl<"c",43139>(), var2);
   }

   static {
      b();
      long var0 = b ^ 87564793921619L;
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
      String var6 = "<t\u0099&a ±ÇK©«2\u001fø¸º";
      int var7 = "<t\u0099&a ±ÇK©«2\u001fø¸º".length();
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

      f = var8;
      g = new Integer[2];
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43140>()) ^ (int)Constants.ci<"c",5114>();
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
         long var5 = f[var3];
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
                  Cipher.getInstance((String)Constants.cs<"c",26069>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26070>()),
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
            throw new RuntimeException((String)Constants.cs<"c",26071>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5115>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5116>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5117>()) << 8
            | var10[7] & (int)Constants.ci<"c",5118>();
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
            (String)Constants.cs<"c",26072>() + (String)Constants.cs<"c",26073>() + var1 + (String)Constants.cs<"c",26074>() + var2.toString(), var5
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
               case 0 -> 12;
               case 1 -> 19;
               case 2 -> 17;
               case 3 -> 32;
               case 4 -> 41;
               case 5 -> 33;
               case 6 -> 34;
               case 7 -> 27;
               case 8 -> 25;
               case 9 -> 11;
               case 10 -> 23;
               case 11 -> 36;
               case 12 -> 4;
               case 13 -> 5;
               case 14 -> 55;
               case 15 -> 28;
               case 16 -> 63;
               case 17 -> 2;
               case 18 -> 38;
               case 19 -> 58;
               case 20 -> 60;
               case 21 -> 40;
               case 22 -> 48;
               case 23 -> 51;
               case 24 -> 37;
               case 25 -> 1;
               case 26 -> 61;
               case 27 -> 15;
               case 28 -> 59;
               case 29 -> 35;
               case 30 -> 57;
               case 31 -> 53;
               case 32 -> 26;
               case 33 -> 9;
               case 34 -> 30;
               case 35 -> 14;
               case 36 -> 50;
               case 37 -> 46;
               case 38 -> 20;
               case 39 -> 16;
               case 40 -> 24;
               case 41 -> 18;
               case 42 -> 3;
               case 43 -> 7;
               case 44 -> 10;
               case 45 -> 29;
               case 46 -> 42;
               case 47 -> 0;
               case 48 -> 52;
               case 49 -> 54;
               case 50 -> 43;
               case 51 -> 8;
               case 52 -> 6;
               case 53 -> 44;
               case 54 -> 21;
               case 55 -> 49;
               case 56 -> 31;
               case 57 -> 13;
               case 58 -> 56;
               case 59 -> 62;
               case 60 -> 22;
               case 61 -> 47;
               case 62 -> 39;
               default -> 45;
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
      l[0] = (String)Constants.cs<"c",26075>();
      var10000[1] = (String)Constants.cs<"c",26076>();
      var10000[2] = void.class;
      m[2] = (String)Constants.cs<"c",26077>();
      var10000[3] = (String)Constants.cs<"c",26078>();
      var10000[4] = (String)Constants.cs<"c",26079>();
      var10000[5] = (String)Constants.cs<"c",26080>();
      var10000[6] = (String)Constants.cs<"c",26081>();
      var10000[7] = (String)Constants.cs<"c",26082>();
      var10000[8] = (String)Constants.cs<"c",26083>();
      var10000[9] = (String)Constants.cs<"c",26084>();
      var10000[10] = boolean.class;
      m[10] = (String)Constants.cs<"c",26085>();
      var10000[11] = (String)Constants.cs<"c",26086>();
      var10000[12] = (String)Constants.cs<"c",26087>();
      var10000[13] = (String)Constants.cs<"c",26088>();
      var10000[14] = (String)Constants.cs<"c",26089>();
      var10000[15] = (String)Constants.cs<"c",26090>();
      var10000[16] = (String)Constants.cs<"c",26091>();
      var10000[17] = (String)Constants.cs<"c",26092>();
      var10000[18] = (String)Constants.cs<"c",26093>();
      var10000[19] = (String)Constants.cs<"c",26094>();
      var10000[20] = int.class;
      m[20] = (String)Constants.cs<"c",26095>();
      var10000[21] = (String)Constants.cs<"c",26096>();
      var10000[22] = (String)Constants.cs<"c",26097>();
      var10000[23] = (String)Constants.cs<"c",26098>();
      var10000[24] = (String)Constants.cs<"c",26099>();
      var10000[25] = (String)Constants.cs<"c",26100>();
      var10000[26] = (String)Constants.cs<"c",26101>();
      var10000[27] = (String)Constants.cs<"c",26102>();
      var10000[28] = (String)Constants.cs<"c",26103>();
      var10000[29] = (String)Constants.cs<"c",26104>();
      var10000[30] = (String)Constants.cs<"c",26105>();
      var10000[31] = (String)Constants.cs<"c",26106>();
      var10000[32] = (String)Constants.cs<"c",26107>();
      var10000[33] = (String)Constants.cs<"c",26108>();
      var10000[34] = (String)Constants.cs<"c",26109>();
      var10000[35] = (String)Constants.cs<"c",26110>();
      var10000[36] = (String)Constants.cs<"c",26111>();
      var10000[37] = (String)Constants.cs<"c",26112>();
      var10000[38] = (String)Constants.cs<"c",26113>();
      var10000[39] = (String)Constants.cs<"c",26114>();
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

            if (var12.getName().equals((String)Constants.cs<"c",26115>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26116>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",43141>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26117>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",43142>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26118>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26119>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26120>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",43143>(), 0L);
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
         if (var8 != 254 && var8 != 'y' && var8 != 'b' && var8 != 253) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == (int)Constants.ci<"c",5119>()) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26121>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26122>()))
            .append((String)Constants.cs<"c",26123>())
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
            (String)Constants.cs<"c",26124>() + (String)Constants.cs<"c",26125>() + var1 + (String)Constants.cs<"c",26126>() + var2.toString(), var5
         );
      }
   }
}
