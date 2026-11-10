package dev.krypton;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 93 extends InputStream {
   final ByteBuffer 8;
   final 46 9;
   final SelectionKey 5;
   private static final long a = dev.krypton.d.a(2322546688810851175L, -5815707463685703539L, MethodHandles.lookup().lookupClass()).a(250834471798572L);
   private static final long b;
   private static final long c;
   private static final Object[] d = new Object[37];
   private static final String[] e = new String[37];

   _3/* $VF was: 93*/(5n var1, ByteBuffer var2, 46 var3, SelectionKey var4) {
      this.8 = var2;
      this.9 = var3;
      this.5 = var4;
   }

   @Override
   public int read() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/93.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47270 ]
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic dev/krypton/4b.4 ()Z
      // 0b: istore 3
      // 0c: bipush 1
      // 0d: newarray 8
      // 0f: astore 4
      // 11: aload 0
      // 12: aload 4
      // 14: bipush 0
      // 15: bipush 1
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47271 ]
      // 19: lload 1
      // 1a: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;IIJJ)I bsm=dev/krypton/93.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: iload 3
      // 20: ifeq 39
      // 23: ifge 35
      // 26: goto 2d
      // 29: invokestatic dev/krypton/93.a (Ljava/io/IOException;)Ljava/io/IOException;
      // 2c: athrow
      // 2d: bipush -1
      // 2e: goto 3e
      // 31: invokestatic dev/krypton/93.a (Ljava/io/IOException;)Ljava/io/IOException;
      // 34: athrow
      // 35: aload 4
      // 37: bipush 0
      // 38: baload
      // 39: getstatic dev/krypton/93.b J
      // 3c: l2i
      // 3d: iand
      // 3e: ireturn
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      long var4 = a ^ (long)Constants.cl<"c",47272>();
      long var6 = (var4 ^ (long)Constants.cl<"c",47273>()) & (long)Constants.cl<"c",47274>();
      long var8 = (var4 ^ (long)Constants.cl<"c",47275>()) & (long)Constants.cl<"c",47276>();
      boolean var10 = 4b.1();

      label36: {
         ByteBuffer var10000;
         label31: {
            try {
               var10000 = a<"a">(this, (long)Constants.cl<"c",47277>(), var4);
               if (var10) {
                  break label31;
               }

               if (a<"j">(var10000, (long)Constants.cl<"c",47278>(), var4)) {
                  break label36;
               }
            } catch (IOException var15) {
               throw a(var15);
            }

            var10000 = a<"s">(var1, var2, var3, (long)Constants.cl<"c",47284>(), var4);
         }

         ByteBuffer var16 = var10000;
         long var12 = a<"s">((long)Constants.cl<"c",47285>(), var4)
            + a<"j">(a<"û">((long)Constants.cl<"c",47286>(), var4), c, (long)Constants.cl<"c",47287>(), var4);

         int var14;
         while ((var14 = a<"j">(a<"a">(this, (long)Constants.cl<"c",47288>(), var4), new Object[]{var8, var16}, (long)Constants.cl<"c",47289>(), var4)) == 0) {
            SelectionKey var17 = a<"a">(this, (long)Constants.cl<"c",47290>(), var4);
            46 var10001 = a<"a">(this, (long)Constants.cl<"c",47291>(), var4);
            Object[] var10005 = new Object[]{null, null, null, var6};
            var10005[2] = var12;
            var10005[1] = var10001;
            var10005[0] = var17;
            a<"s">(var10005, (long)Constants.cl<"c",47292>(), var4);
            if (var10) {
               break;
            }
         }

         return var14;
      }

      int var11 = a<"s">(
         var3, a<"j">(a<"a">(this, (long)Constants.cl<"c",47279>(), var4), (long)Constants.cl<"c",47280>(), var4), (long)Constants.cl<"c",47281>(), var4
      );
      a<"j">(a<"a">(this, (long)Constants.cl<"c",47282>(), var4), var1, var2, var11, (long)Constants.cl<"c",47283>(), var4);
      return var11;
   }

   @Override
   public void close() throws IOException {
      long var1 = a ^ (long)Constants.cl<"c",47293>();
      long var3 = (var1 ^ (long)Constants.cl<"c",47294>()) & (long)Constants.cl<"c",47295>();
      a<"j">(a<"a">(this, (long)Constants.cl<"c",47296>(), var1), new Object[]{var3}, (long)Constants.cl<"c",47297>(), var1);
      a<"j">(a<"j">(a<"a">(this, (long)Constants.cl<"c",47298>(), var1), (long)Constants.cl<"c",47299>(), var1), (long)Constants.cl<"c",47300>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(93.class, 41);
      a();
      long var5 = a ^ 29119565915272L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = -8514820185412310641L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var14 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4988275120622660761L;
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
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var16;
   }

   private static IOException a(IOException var0) {
      return var0;
   }

   private static native int a(long var0, long var2);

   private static void a() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",29022>();
      var10000[1] = (String)Constants.cs<"c",29023>();
      var10000[2] = int.class;
      e[2] = (String)Constants.cs<"c",29024>();
      var10000[3] = (String)Constants.cs<"c",29025>();
      var10000[4] = boolean.class;
      e[4] = (String)Constants.cs<"c",29026>();
      var10000[5] = (String)Constants.cs<"c",29027>();
      var10000[6] = (String)Constants.cs<"c",29028>();
      var10000[7] = (String)Constants.cs<"c",29029>();
      var10000[8] = (String)Constants.cs<"c",29030>();
      var10000[9] = (String)Constants.cs<"c",29031>();
      var10000[10] = (String)Constants.cs<"c",29032>();
      var10000[11] = (String)Constants.cs<"c",29033>();
      var10000[12] = long.class;
      e[12] = (String)Constants.cs<"c",29034>();
      var10000[13] = (String)Constants.cs<"c",29035>();
      var10000[14] = (String)Constants.cs<"c",29036>();
      var10000[15] = void.class;
      e[15] = (String)Constants.cs<"c",29037>();
      var10000[16] = (String)Constants.cs<"c",29038>();
      var10000[17] = (String)Constants.cs<"c",29039>();
      var10000[18] = (String)Constants.cs<"c",29040>();
      var10000[19] = (String)Constants.cs<"c",29041>();
      var10000[20] = (String)Constants.cs<"c",29042>();
      var10000[21] = (String)Constants.cs<"c",29043>();
      var10000[22] = (String)Constants.cs<"c",29044>();
      var10000[23] = (String)Constants.cs<"c",29045>();
      var10000[24] = (String)Constants.cs<"c",29046>();
      var10000[25] = (String)Constants.cs<"c",29047>();
      var10000[26] = (String)Constants.cs<"c",29048>();
      var10000[27] = (String)Constants.cs<"c",29049>();
      var10000[28] = (String)Constants.cs<"c",29050>();
      var10000[29] = (String)Constants.cs<"c",29051>();
      var10000[30] = (String)Constants.cs<"c",29052>();
      var10000[31] = (String)Constants.cs<"c",29053>();
      var10000[32] = (String)Constants.cs<"c",29054>();
      var10000[33] = (String)Constants.cs<"c",29055>();
      var10000[34] = (String)Constants.cs<"c",29056>();
      var10000[35] = (String)Constants.cs<"c",29057>();
      var10000[36] = (String)Constants.cs<"c",29058>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",29059>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29060>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47301>(), 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",29061>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47302>(), 0L);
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
                     d[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",29062>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29063>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29064>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47303>(), 0L);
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
         if (var8 != 'a' && var8 != 253 && var8 != 251 && var8 != 234) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29065>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29066>()))
            .append((String)Constants.cs<"c",29067>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",29068>() + (String)Constants.cs<"c",29069>() + var1 + (String)Constants.cs<"c",29070>() + var2.toString(), var5
         );
      }
   }
}
