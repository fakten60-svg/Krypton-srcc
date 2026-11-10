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

public class 3Z {
   public int 1;
   public int 0;
   private static String 4;
   private static final long a = dev.krypton.d.a(-8290613523174450440L, -4250716416976334559L, MethodHandles.lookup().lookupClass()).a(116615397166634L);
   private static final long b;
   private static final Object[] c = new Object[5];
   private static final String[] d = new String[5];

   public _Z/* $VF was: 3Z*/(int var1, long var2, int var4) {
      var2 = a ^ var2;
      super();
      a<"Þ">(this, var1, (long)Constants.cl<"c",14991>(), var2);
      a<"Þ">(this, var4, (long)Constants.cl<"c",14992>(), var2);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/3Z.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14993 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/3Z.3 ()Ljava/lang/String;
      // 0b: astore 4
      // 0d: aload 0
      // 0e: aload 4
      // 10: ifnull 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23: athrow
      // 24: aload 1
      // 25: instanceof dev/krypton/3Z
      // 28: aload 4
      // 2a: ifnull 4a
      // 2d: ifeq 42
      // 30: goto 37
      // 33: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36: athrow
      // 37: aload 1
      // 38: checkcast dev/krypton/3Z
      // 3b: astore 5
      // 3d: aload 4
      // 3f: ifnonnull 4b
      // 42: bipush 0
      // 43: goto 4a
      // 46: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 49: athrow
      // 4a: ireturn
      // 4b: aload 0
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14994 ]
      // 4f: lload 2
      // 50: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/3Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 5
      // 57: aload 4
      // 59: ifnull 8e
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14995 ]
      // 5f: lload 2
      // 60: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/3Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: if_icmpne a5
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e: athrow
      // 6f: aload 0
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14996 ]
      // 73: lload 2
      // 74: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/3Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: aload 4
      // 7b: ifnull a2
      // 7e: goto 85
      // 81: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 84: athrow
      // 85: aload 5
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d: athrow
      // 8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14997 ]
      // 91: lload 2
      // 92: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/3Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: if_icmpne a5
      // 9a: bipush 1
      // 9b: goto a2
      // 9e: invokestatic dev/krypton/3Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a1: athrow
      // a2: goto a6
      // a5: bipush 0
      // a6: ireturn
   }

   @Override
   public int hashCode() {
      long var1 = a ^ (long)Constants.cl<"c",14998>();
      return a<"u">(this, (long)Constants.cl<"c",14999>(), var1) * (int)b + a<"u">(this, (long)Constants.cl<"c",15000>(), var1);
   }

   public static void _/* $VF was: 0*/(String var0) {
      4 = var0;
   }

   public static String _/* $VF was: 3*/() {
      return 4;
   }

   static {
      a.b804821ee8d998c32.a.init(3Z.class, 137);
      a();
      long var0 = a ^ 27065849022987L;
      0("jEFdW");
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2973732174763212777L;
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

   private static 2Q a(2Q var0) {
      return var0;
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
               case 0 -> 22;
               case 1 -> 41;
               case 2 -> 15;
               case 3 -> 48;
               case 4 -> 46;
               case 5 -> 50;
               case 6 -> 57;
               case 7 -> 47;
               case 8 -> 4;
               case 9 -> 52;
               case 10 -> 43;
               case 11 -> 5;
               case 12 -> 59;
               case 13 -> 54;
               case 14 -> 35;
               case 15 -> 21;
               case 16 -> 17;
               case 17 -> 44;
               case 18 -> 10;
               case 19 -> 26;
               case 20 -> 13;
               case 21 -> 63;
               case 22 -> 36;
               case 23 -> 58;
               case 24 -> 1;
               case 25 -> 20;
               case 26 -> 34;
               case 27 -> 38;
               case 28 -> 2;
               case 29 -> 53;
               case 30 -> 9;
               case 31 -> 51;
               case 32 -> 56;
               case 33 -> 14;
               case 34 -> 40;
               case 35 -> 37;
               case 36 -> 49;
               case 37 -> 31;
               case 38 -> 39;
               case 39 -> 7;
               case 40 -> 23;
               case 41 -> 29;
               case 42 -> 45;
               case 43 -> 0;
               case 44 -> 42;
               case 45 -> 33;
               case 46 -> 62;
               case 47 -> 12;
               case 48 -> 24;
               case 49 -> 32;
               case 50 -> 16;
               case 51 -> 27;
               case 52 -> 30;
               case 53 -> 18;
               case 54 -> 55;
               case 55 -> 61;
               case 56 -> 25;
               case 57 -> 11;
               case 58 -> 60;
               case 59 -> 28;
               case 60 -> 19;
               case 61 -> 6;
               case 62 -> 8;
               default -> 3;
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
      c[0] = (String)Constants.cs<"c",8482>();
      var10000[1] = int.class;
      d[1] = (String)Constants.cs<"c",8483>();
      var10000[2] = (String)Constants.cs<"c",8484>();
      var10000[3] = (String)Constants.cs<"c",8485>();
      var10000[4] = (String)Constants.cs<"c",8486>();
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

            if (var12.getName().equals((String)Constants.cs<"c",8487>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",8488>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",15001>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",8489>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",15002>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",8490>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",8491>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",8492>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",15003>(), 0L);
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
         if (var8 != 'u' && var8 != 222 && var8 != 202 && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",8493>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",8494>()))
            .append((String)Constants.cs<"c",8495>())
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
            (String)Constants.cs<"c",8496>() + (String)Constants.cs<"c",8497>() + var1 + (String)Constants.cs<"c",8498>() + var2.toString(), var5
         );
      }
   }
}
