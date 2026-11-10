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

public class 2s extends 2M {
   final 5n 6;
   private static final long a = dev.krypton.d.a(2390309760905407747L, -8966521902215653337L, MethodHandles.lookup().lookupClass()).a(232936014430312L);
   private static final long b;
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   _s/* $VF was: 2s*/(5n var1) {
      this.6 = var1;
   }

   @Override
   public void _/* $VF was: 0*/(0O param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/2s.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6409 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6410 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6411 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6412 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6413 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/4b.1 ()Z
      // 23: istore 8
      // 25: aload 0
      // 26: iload 8
      // 28: ifne 4f
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6414 ]
      // 2e: lload 2
      // 2f: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/5n; bsm=dev/krypton/2s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6415 ]
      // 37: lload 2
      // 38: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/2s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ifne ba
      // 40: goto 47
      // 43: invokestatic dev/krypton/2s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46: athrow
      // 47: aload 0
      // 48: goto 4f
      // 4b: invokestatic dev/krypton/2s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e: athrow
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6416 ]
      // 52: lload 2
      // 53: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/5n; bsm=dev/krypton/2s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: lload 6
      // 5a: bipush 1
      // 5b: anewarray 80
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6417 ]
      // 6a: lload 2
      // 6b: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/2s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: iload 8
      // 72: ifne 8a
      // 75: ifeq ba
      // 78: goto 7f
      // 7b: invokestatic dev/krypton/2s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e: athrow
      // 7f: aload 1
      // 80: invokevirtual 0O.9 ()I
      // 83: goto 8a
      // 86: invokestatic dev/krypton/2s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 89: athrow
      // 8a: getstatic dev/krypton/2s.b J
      // 8d: l2i
      // 8e: if_icmpne ba
      // 91: aload 0
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6418 ]
      // 95: lload 2
      // 96: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/5n; bsm=dev/krypton/2s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: lload 4
      // 9d: bipush 1
      // 9e: anewarray 80
      // a1: dup_x2
      // a2: dup_x2
      // a3: pop
      // a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a7: bipush 0
      // a8: swap
      // a9: aastore
      // aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6419 ]
      // ad: lload 2
      // ae: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/2s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: goto ba
      // b6: invokestatic dev/krypton/2s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b9: athrow
      // ba: return
   }

   static {
      a.b804821ee8d998c32.a.init(2s.class, 128);
      a();
      long var0 = a ^ 63148779119411L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5218164292279050183L;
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
               case 0 -> 8;
               case 1 -> 0;
               case 2 -> 44;
               case 3 -> 52;
               case 4 -> 29;
               case 5 -> 43;
               case 6 -> 15;
               case 7 -> 55;
               case 8 -> 27;
               case 9 -> 45;
               case 10 -> 18;
               case 11 -> 50;
               case 12 -> 28;
               case 13 -> 48;
               case 14 -> 14;
               case 15 -> 35;
               case 16 -> 23;
               case 17 -> 42;
               case 18 -> 60;
               case 19 -> 5;
               case 20 -> 25;
               case 21 -> 1;
               case 22 -> 13;
               case 23 -> 9;
               case 24 -> 41;
               case 25 -> 16;
               case 26 -> 40;
               case 27 -> 62;
               case 28 -> 36;
               case 29 -> 24;
               case 30 -> 34;
               case 31 -> 6;
               case 32 -> 22;
               case 33 -> 57;
               case 34 -> 2;
               case 35 -> 38;
               case 36 -> 37;
               case 37 -> 54;
               case 38 -> 39;
               case 39 -> 58;
               case 40 -> 31;
               case 41 -> 56;
               case 42 -> 33;
               case 43 -> 49;
               case 44 -> 11;
               case 45 -> 17;
               case 46 -> 63;
               case 47 -> 10;
               case 48 -> 21;
               case 49 -> 4;
               case 50 -> 26;
               case 51 -> 19;
               case 52 -> 59;
               case 53 -> 32;
               case 54 -> 20;
               case 55 -> 3;
               case 56 -> 30;
               case 57 -> 7;
               case 58 -> 46;
               case 59 -> 61;
               case 60 -> 47;
               case 61 -> 53;
               case 62 -> 51;
               default -> 12;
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
      c[0] = (String)Constants.cs<"c",5117>();
      var10000[1] = boolean.class;
      d[1] = (String)Constants.cs<"c",5118>();
      var10000[2] = (String)Constants.cs<"c",5119>();
      var10000[3] = void.class;
      d[3] = (String)Constants.cs<"c",5120>();
      var10000[4] = (String)Constants.cs<"c",5121>();
      var10000[5] = (String)Constants.cs<"c",5122>();
      var10000[6] = (String)Constants.cs<"c",5123>();
      var10000[7] = (String)Constants.cs<"c",5124>();
      var10000[8] = (String)Constants.cs<"c",5125>();
      var10000[9] = (String)Constants.cs<"c",5126>();
      var10000[10] = (String)Constants.cs<"c",5127>();
      var10000[11] = (String)Constants.cs<"c",5128>();
   }

   private static native Class b(long var0, long var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",5129>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5130>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",6420>(), 0L);
            }
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

            if (var23.getName().equals((String)Constants.cs<"c",5131>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6421>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5132>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5133>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5134>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6422>(), 0L);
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
         if (var8 != 'Z' && var8 != 'e' && var8 != 204 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
            .append((String)Constants.cs<"c",5135>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5136>()))
            .append((String)Constants.cs<"c",5137>())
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
            (String)Constants.cs<"c",5138>() + (String)Constants.cs<"c",5139>() + var1 + (String)Constants.cs<"c",5140>() + var2.toString(), var5
         );
      }
   }
}
