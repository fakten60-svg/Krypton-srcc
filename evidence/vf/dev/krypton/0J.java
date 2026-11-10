package dev.krypton;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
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
import net.minecraft.class_10789;
import net.minecraft.class_2960;

public class 0J {
   private final Builder 2;
   private boolean 7;
   private static final long a = dev.krypton.d.a(6044399460744091827L, 7596002690552246641L, MethodHandles.lookup().lookupClass()).a(161554944701594L);
   private static final long b;
   private static final Object[] c = new Object[30];
   private static final String[] d = new String[30];

   public _J/* $VF was: 0J*/(char var1, Snippet[] var2, short var3, int var4) {
      long var5 = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      super();
      this.2 = a<"D">(new Snippet[0], (long)Constants.cl<"c",273>(), var5);

      for (Snippet var10 : var2) {
         ((9U)a<"S">(this, (long)Constants.cl<"c",274>(), var5)).invokeWithSnippet(var10);
         if (var3 < 0) {
            break;
         }
      }
   }

   public 0J _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      a<"X">(this, (boolean)((int)b), (long)Constants.cl<"c",275>(), var2);
      return this;
   }

   public 0J _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",276>(), var2), (class_2960)var1[0], (long)Constants.cl<"c",277>(), var2);
      return this;
   }

   public 0J _/* $VF was: 7*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",278>(), var3), (VertexFormat)var1[0], (class_5596)var1[2], (long)Constants.cl<"c",279>(), var3);
      return this;
   }

   public 0J _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",280>(), var2), (class_2960)var1[0], (long)Constants.cl<"c",281>(), var2);
      return this;
   }

   public 0J _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",282>(), var3), (class_2960)var1[1], (long)Constants.cl<"c",283>(), var3);
      return this;
   }

   public 0J _/* $VF was: 3*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",284>(), var3), (String)var1[1], (long)Constants.cl<"c",285>(), var3);
      return this;
   }

   public 0J _/* $VF was: 5*/(Object[] var1) {
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",286>(), var4), (String)var1[1], (class_10789)var1[2], (long)Constants.cl<"c",287>(), var4);
      return this;
   }

   public 0J _J/* $VF was: 3J*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",288>(), var2), (DepthTestFunction)var1[1], (long)Constants.cl<"c",289>(), var2);
      return this;
   }

   public 0J _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",290>(), var3), (Boolean)var1[1], (long)Constants.cl<"c",291>(), var3);
      return this;
   }

   public 0J _/* $VF was: 4*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",292>(), var3), (BlendFunction)var1[0], (long)Constants.cl<"c",293>(), var3);
      return this;
   }

   public 0J _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      a<"Q">(a<"S">(this, (long)Constants.cl<"c",294>(), var2), (Boolean)var1[0], (long)Constants.cl<"c",295>(), var2);
      return this;
   }

   public RenderPipeline _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      RenderPipeline var4 = a<"Q">(a<"S">(this, (long)Constants.cl<"c",296>(), var2), (long)Constants.cl<"c",297>(), var2);
      a<"Q">((0e)var4, a<"S">(this, (long)Constants.cl<"c",298>(), var2), (long)Constants.cl<"c",299>(), var2);
      return var4;
   }

   static {
      a();
      long var0 = a ^ 50241567795544L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -1156011343481500055L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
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
               case 0 -> 62;
               case 1 -> 49;
               case 2 -> 47;
               case 3 -> 63;
               case 4 -> 11;
               case 5 -> 18;
               case 6 -> 4;
               case 7 -> 29;
               case 8 -> 39;
               case 9 -> 22;
               case 10 -> 31;
               case 11 -> 32;
               case 12 -> 43;
               case 13 -> 13;
               case 14 -> 58;
               case 15 -> 26;
               case 16 -> 30;
               case 17 -> 7;
               case 18 -> 42;
               case 19 -> 44;
               case 20 -> 14;
               case 21 -> 53;
               case 22 -> 2;
               case 23 -> 21;
               case 24 -> 46;
               case 25 -> 20;
               case 26 -> 59;
               case 27 -> 61;
               case 28 -> 12;
               case 29 -> 8;
               case 30 -> 52;
               case 31 -> 38;
               case 32 -> 9;
               case 33 -> 33;
               case 34 -> 6;
               case 35 -> 24;
               case 36 -> 55;
               case 37 -> 1;
               case 38 -> 41;
               case 39 -> 34;
               case 40 -> 19;
               case 41 -> 5;
               case 42 -> 40;
               case 43 -> 17;
               case 44 -> 25;
               case 45 -> 15;
               case 46 -> 23;
               case 47 -> 3;
               case 48 -> 45;
               case 49 -> 35;
               case 50 -> 50;
               case 51 -> 54;
               case 52 -> 36;
               case 53 -> 60;
               case 54 -> 0;
               case 55 -> 10;
               case 56 -> 16;
               case 57 -> 27;
               case 58 -> 48;
               case 59 -> 57;
               case 60 -> 28;
               case 61 -> 56;
               case 62 -> 37;
               default -> 51;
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
      Object[] var10000 = c;
      c[0] = (String)Constants.cs<"c",338>();
      var10000[1] = (String)Constants.cs<"c",339>();
      var10000[2] = (String)Constants.cs<"c",340>();
      var10000[3] = (String)Constants.cs<"c",341>();
      var10000[4] = (String)Constants.cs<"c",342>();
      var10000[5] = (String)Constants.cs<"c",343>();
      var10000[6] = boolean.class;
      d[6] = (String)Constants.cs<"c",344>();
      var10000[7] = (String)Constants.cs<"c",345>();
      var10000[8] = void.class;
      d[8] = (String)Constants.cs<"c",346>();
      var10000[9] = (String)Constants.cs<"c",347>();
      var10000[10] = (String)Constants.cs<"c",348>();
      var10000[11] = (String)Constants.cs<"c",349>();
      var10000[12] = (String)Constants.cs<"c",350>();
      var10000[13] = (String)Constants.cs<"c",351>();
      var10000[14] = (String)Constants.cs<"c",352>();
      var10000[15] = (String)Constants.cs<"c",353>();
      var10000[16] = (String)Constants.cs<"c",354>();
      var10000[17] = (String)Constants.cs<"c",355>();
      var10000[18] = (String)Constants.cs<"c",356>();
      var10000[19] = (String)Constants.cs<"c",357>();
      var10000[20] = (String)Constants.cs<"c",358>();
      var10000[21] = (String)Constants.cs<"c",359>();
      var10000[22] = (String)Constants.cs<"c",360>();
      var10000[23] = (String)Constants.cs<"c",361>();
      var10000[24] = (String)Constants.cs<"c",362>();
      var10000[25] = (String)Constants.cs<"c",363>();
      var10000[26] = (String)Constants.cs<"c",364>();
      var10000[27] = (String)Constants.cs<"c",365>();
      var10000[28] = (String)Constants.cs<"c",366>();
      var10000[29] = (String)Constants.cs<"c",367>();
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

            if (var12.getName().equals((String)Constants.cs<"c",368>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",369>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",300>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",370>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",301>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",371>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",372>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",373>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",302>(), 0L);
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
         if (var8 != 'S' && var8 != 'X' && var8 != 'O' && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",374>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",375>()))
            .append((String)Constants.cs<"c",376>())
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
            (String)Constants.cs<"c",377>() + (String)Constants.cs<"c",378>() + var1 + (String)Constants.cs<"c",379>() + var2.toString(), var5
         );
      }
   }
}
