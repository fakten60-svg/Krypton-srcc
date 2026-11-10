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

public enum 1H {
   public static final 1H 9;
   public static final 1H 0;
   public static final 1H 3;
   private final String 7;
   private static int 8;
   private static final long a = d.a(-911459907871962796L, 2475345725255495842L, MethodHandles.lookup().lookupClass()).a(8068641148725L);
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   private _H/* $VF was: 1H*/(String var3) {
      this.7 = var3;
   }

   public boolean _/* $VF was: 3*/() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1H.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2749 ]
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 0b: astore 3
      // 0c: aload 0
      // 0d: aload 3
      // 0e: ifnonnull 2c
      // 11: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2750 ]
      // 14: lload 1
      // 15: invokedynamic Ì (JJ)Ldev/krypton/1H; bsm=dev/krypton/1H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: if_acmpeq 38
      // 1d: goto 24
      // 20: invokestatic dev/krypton/1H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23: athrow
      // 24: aload 0
      // 25: goto 2c
      // 28: invokestatic dev/krypton/1H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b: athrow
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2751 ]
      // 2f: lload 1
      // 30: invokedynamic Ì (JJ)Ldev/krypton/1H; bsm=dev/krypton/1H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: if_acmpne 40
      // 38: bipush 1
      // 39: goto 41
      // 3c: invokestatic dev/krypton/1H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: bipush 0
      // 41: ireturn
   }

   public boolean _/* $VF was: 5*/() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1H.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2752 ]
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 0b: astore 3
      // 0c: aload 0
      // 0d: aload 3
      // 0e: ifnonnull 2c
      // 11: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2753 ]
      // 14: lload 1
      // 15: invokedynamic Ì (JJ)Ldev/krypton/1H; bsm=dev/krypton/1H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: if_acmpeq 38
      // 1d: goto 24
      // 20: invokestatic dev/krypton/1H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23: athrow
      // 24: aload 0
      // 25: goto 2c
      // 28: invokestatic dev/krypton/1H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b: athrow
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2754 ]
      // 2f: lload 1
      // 30: invokedynamic Ì (JJ)Ldev/krypton/1H; bsm=dev/krypton/1H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: if_acmpne 40
      // 38: bipush 1
      // 39: goto 41
      // 3c: invokestatic dev/krypton/1H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: bipush 0
      // 41: ireturn
   }

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",2755>();
      return a<"à">(this, (long)Constants.cl<"c",2756>(), var1);
   }

   static {
      long var9 = a ^ 24676150403249L;
      a();
      if (0() != 0) {
         4(29);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[6];
      int var6 = 0;
      String var5 = "Ûp\u0018#\u008e;ÐÁ\bÛp\u0018#\u008e;ÐÁ\bm\u0019Rê\u0090'ä¬\bA»é\u008d>ñôÑ";
      int var7 = "Ûp\u0018#\u008e;ÐÁ\bÛp\u0018#\u008e;ÐÁ\bm\u0019Rê\u0090'ä¬\bA»é\u008d>ñôÑ".length();
      char var4 = '\b';
      int var12 = -1;

      label32:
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
                     9 = new 1H(var0[5]);
                     0 = new 1H(var0[4]);
                     3 = new 1H(var0[1]);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label32;
                  }

                  var5 = "A»é\u008d>ñôÑ\bm\u0019Rê\u0090'ä¬";
                  var7 = "A»é\u008d>ñôÑ\bm\u0019Rê\u0090'ä¬".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   public static void _/* $VF was: 4*/(int var0) {
      8 = var0;
   }

   public static int _/* $VF was: 0*/() {
      return 8;
   }

   public static int _/* $VF was: 1*/() {
      int var0 = 0();
      return var0 == 0 ? 111 : 0;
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
         if ((var5 = (int)Constants.ci<"c",350>() & var0[var4]) < 192) {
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
               case 0 -> 43;
               case 1 -> 0;
               case 2 -> 50;
               case 3 -> 55;
               case 4 -> 46;
               case 5 -> 2;
               case 6 -> 19;
               case 7 -> 32;
               case 8 -> 23;
               case 9 -> 62;
               case 10 -> 39;
               case 11 -> 61;
               case 12 -> 59;
               case 13 -> 15;
               case 14 -> 35;
               case 15 -> 29;
               case 16 -> 47;
               case 17 -> 22;
               case 18 -> 10;
               case 19 -> 3;
               case 20 -> 5;
               case 21 -> 60;
               case 22 -> 36;
               case 23 -> 4;
               case 24 -> 41;
               case 25 -> 6;
               case 26 -> 31;
               case 27 -> 51;
               case 28 -> 58;
               case 29 -> 37;
               case 30 -> 28;
               case 31 -> 12;
               case 32 -> 21;
               case 33 -> 52;
               case 34 -> 24;
               case 35 -> 57;
               case 36 -> 7;
               case 37 -> 42;
               case 38 -> 27;
               case 39 -> 34;
               case 40 -> 13;
               case 41 -> 48;
               case 42 -> 16;
               case 43 -> 49;
               case 44 -> 53;
               case 45 -> 17;
               case 46 -> 26;
               case 47 -> 9;
               case 48 -> 44;
               case 49 -> 11;
               case 50 -> 20;
               case 51 -> 8;
               case 52 -> 30;
               case 53 -> 25;
               case 54 -> 63;
               case 55 -> 54;
               case 56 -> 38;
               case 57 -> 33;
               case 58 -> 14;
               case 59 -> 1;
               case 60 -> 18;
               case 61 -> 56;
               case 62 -> 40;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",2187>();
      var10000[1] = (String)Constants.cs<"c",2188>();
      var10000[2] = (String)Constants.cs<"c",2189>();
      var10000[3] = (String)Constants.cs<"c",2190>();
      var10000[4] = (String)Constants.cs<"c",2191>();
      var10000[5] = (String)Constants.cs<"c",2192>();
      var10000[6] = (String)Constants.cs<"c",2193>();
      var10000[7] = (String)Constants.cs<"c",2194>();
      var10000[8] = (String)Constants.cs<"c",2195>();
      var10000[9] = (String)Constants.cs<"c",2196>();
      var10000[10] = (String)Constants.cs<"c",2197>();
      var10000[11] = (String)Constants.cs<"c",2198>();
      var10000[12] = (String)Constants.cs<"c",2199>();
      var10000[13] = (String)Constants.cs<"c",2200>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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

            if (var12.getName().equals((String)Constants.cs<"c",2201>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2202>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2761>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2203>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2762>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2204>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2205>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2206>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2763>(), 0L);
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
         if (var8 != 224 && var8 != 217 && var8 != 204 && var8 != 223) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2207>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2208>()))
            .append((String)Constants.cs<"c",2209>())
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
            (String)Constants.cs<"c",2210>() + (String)Constants.cs<"c",2211>() + var1 + (String)Constants.cs<"c",2212>() + var2.toString(), var5
         );
      }
   }
}
