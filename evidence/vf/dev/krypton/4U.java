package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_1799;

public class 4u implements 7J {
   private static final long a = d.a(7070660705329255373L, 1736181668518786580L, MethodHandles.lookup().lookupClass()).a(66284443851808L);
   private static final Object[] b = new Object[27];
   private static final String[] c = new String[27];

   _u/* $VF was: 4u*/() {
   }

   @Override
   public List _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return a<"p">((long)Constants.cl<"c",21537>(), var2);
   }

   public String _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return a<"Ö">((3Y)var1[1], (long)Constants.cl<"c",21538>(), var2);
   }

   public class_1799 _/* $VF was: 2*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      return new class_1799(a<"Ö">(a<"Ö">((3Y)var1[1], (long)Constants.cl<"c",21539>(), var3), (long)Constants.cl<"c",21540>(), var3));
   }

   public String _/* $VF was: 3*/(Object[] var1) {
      int var3 = (Integer)var1[3];
      int var5 = (Integer)var1[1];
      int var2 = (Integer)var1[0];
      long var6 = ((long)var2 << 48 | (long)var5 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      return a<"Ö">((3Y)var1[2], (long)Constants.cl<"c",21541>(), var6);
   }

   public 3Y _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic dev/krypton/4u.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: invokestatic dev/krypton/1Q.3 ()I
      // 15: istore 5
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21542 ]
      // 1a: lload 3
      // 1b: invokedynamic p (JJ)Ljava/util/List; bsm=dev/krypton/4u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21543 ]
      // 23: lload 3
      // 24: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/4u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: astore 6
      // 2b: aload 6
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21544 ]
      // 30: lload 3
      // 31: invokedynamic Ö (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ifeq 86
      // 39: aload 6
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21545 ]
      // 3e: lload 3
      // 3f: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: checkcast dev/krypton/3Y
      // 47: astore 7
      // 49: aload 7
      // 4b: iload 5
      // 4d: ifne 80
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21546 ]
      // 53: lload 3
      // 54: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 1
      // 5a: bipush 1
      // 5b: aaload
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21547 ]
      // 5f: lload 3
      // 60: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21548 ]
      // 68: lload 3
      // 69: lcmp
      // 6a: ifle 83
      // 6d: ifeq 81
      // 70: goto 77
      // 73: invokestatic dev/krypton/4u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 76: athrow
      // 77: aload 7
      // 79: goto 80
      // 7c: invokestatic dev/krypton/4u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f: athrow
      // 80: areturn
      // 81: iload 5
      // 83: ifeq 2b
      // 86: aconst_null
      // 87: areturn
   }

   @Override
   public Object _/* $VF was: 2*/(Object[] var1) {
      String var2 = (String)var1[1];
      long var3 = (Long)var1[0];
      long var5 = (var3 ^ (long)Constants.cl<"c",21549>()) & (long)Constants.cl<"c",21550>();
      return a<"Ö">(this, new Object[]{var5, var2}, (long)Constants.cl<"c",21551>(), var3);
   }

   @Override
   public String _/* $VF was: 0*/(long var1, Object var3) {
      long var10001 = (var1 ^ (long)Constants.cl<"c",21552>()) & (long)Constants.cl<"c",21553>();
      int var4 = (int)(var10001 >>> 48);
      int var5 = (int)(var10001 << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      char var7 = (char)var4;
      char var10002 = (char)var5;
      Object[] var10006 = new Object[]{null, null, (3Y)var3, var6};
      var10006[1] = Integer.valueOf(var10002);
      var10006[0] = Integer.valueOf(var7);
      return a<"Ö">(this, var10006, (long)Constants.cl<"c",21554>(), var1);
   }

   @Override
   public class_1799 _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var5 = (var2 ^ (long)Constants.cl<"c",21555>()) & (long)Constants.cl<"c",21556>();
      return a<"Ö">(this, new Object[]{var5, (3Y)var1[1]}, (long)Constants.cl<"c",21557>(), var2);
   }

   @Override
   public String _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[1];
      long var5 = (var2 ^ (long)Constants.cl<"c",21558>()) & (long)Constants.cl<"c",21559>();
      return a<"Ö">(this, new Object[]{var5, (3Y)var1[0]}, (long)Constants.cl<"c",21560>(), var2);
   }

   static {
      a();
   }

   private static 2Q a(2Q var0) {
      return var0;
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
               case 0 -> 10;
               case 1 -> 7;
               case 2 -> 44;
               case 3 -> 13;
               case 4 -> 30;
               case 5 -> 15;
               case 6 -> 17;
               case 7 -> 24;
               case 8 -> 28;
               case 9 -> 25;
               case 10 -> 41;
               case 11 -> 45;
               case 12 -> 32;
               case 13 -> 48;
               case 14 -> 22;
               case 15 -> 37;
               case 16 -> 40;
               case 17 -> 59;
               case 18 -> 20;
               case 19 -> 21;
               case 20 -> 3;
               case 21 -> 18;
               case 22 -> 9;
               case 23 -> 50;
               case 24 -> 12;
               case 25 -> 58;
               case 26 -> 4;
               case 27 -> 35;
               case 28 -> 63;
               case 29 -> 27;
               case 30 -> 49;
               case 31 -> 11;
               case 32 -> 60;
               case 33 -> 62;
               case 34 -> 43;
               case 35 -> 51;
               case 36 -> 23;
               case 37 -> 56;
               case 38 -> 2;
               case 39 -> 34;
               case 40 -> 52;
               case 41 -> 8;
               case 42 -> 14;
               case 43 -> 53;
               case 44 -> 26;
               case 45 -> 19;
               case 46 -> 46;
               case 47 -> 16;
               case 48 -> 47;
               case 49 -> 0;
               case 50 -> 1;
               case 51 -> 55;
               case 52 -> 5;
               case 53 -> 36;
               case 54 -> 54;
               case 55 -> 38;
               case 56 -> 42;
               case 57 -> 39;
               case 58 -> 33;
               case 59 -> 29;
               case 60 -> 57;
               case 61 -> 6;
               case 62 -> 61;
               default -> 31;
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
      b[0] = (String)Constants.cs<"c",12392>();
      var10000[1] = (String)Constants.cs<"c",12393>();
      var10000[2] = (String)Constants.cs<"c",12394>();
      var10000[3] = (String)Constants.cs<"c",12395>();
      var10000[4] = (String)Constants.cs<"c",12396>();
      var10000[5] = boolean.class;
      c[5] = (String)Constants.cs<"c",12397>();
      var10000[6] = (String)Constants.cs<"c",12398>();
      var10000[7] = (String)Constants.cs<"c",12399>();
      var10000[8] = (String)Constants.cs<"c",12400>();
      var10000[9] = (String)Constants.cs<"c",12401>();
      var10000[10] = (String)Constants.cs<"c",12402>();
      var10000[11] = (String)Constants.cs<"c",12403>();
      var10000[12] = (String)Constants.cs<"c",12404>();
      var10000[13] = (String)Constants.cs<"c",12405>();
      var10000[14] = (String)Constants.cs<"c",12406>();
      var10000[15] = (String)Constants.cs<"c",12407>();
      var10000[16] = (String)Constants.cs<"c",12408>();
      var10000[17] = (String)Constants.cs<"c",12409>();
      var10000[18] = (String)Constants.cs<"c",12410>();
      var10000[19] = (String)Constants.cs<"c",12411>();
      var10000[20] = (String)Constants.cs<"c",12412>();
      var10000[21] = (String)Constants.cs<"c",12413>();
      var10000[22] = (String)Constants.cs<"c",12414>();
      var10000[23] = (String)Constants.cs<"c",12415>();
      var10000[24] = (String)Constants.cs<"c",12416>();
      var10000[25] = (String)Constants.cs<"c",12417>();
      var10000[26] = (String)Constants.cs<"c",12418>();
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

            if (var12.getName().equals((String)Constants.cs<"c",12419>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12420>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",21561>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12421>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21562>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12422>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12423>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12424>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21563>(), 0L);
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
         if (var8 != 165 && var8 != 'A' && var8 != 'p' && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12425>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12426>()))
            .append((String)Constants.cs<"c",12427>())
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
            (String)Constants.cs<"c",12428>() + (String)Constants.cs<"c",12429>() + var1 + (String)Constants.cs<"c",12430>() + var2.toString(), var5
         );
      }
   }
}
