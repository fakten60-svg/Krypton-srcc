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
import java.util.List;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public class 2w implements 7J {
   private List 0;
   private final Map 6 = new HashMap();
   private static final long a = d.a(-3496443637234290263L, -7553838352500117077L, MethodHandles.lookup().lookupClass()).a(9459265416201L);
   private static final Object[] b = new Object[47];
   private static final String[] c = new String[47];

   _w/* $VF was: 2w*/() {
   }

   @Override
   public List _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",6435>()) & (long)Constants.cl<"c",6436>();
      long var10001 = (var2 ^ (long)Constants.cl<"c",6437>()) & (long)Constants.cl<"c",6438>();
      int var6 = (int)(var10001 >>> 32);
      long var7 = var10001 << 32 >>> 32;
      int var9 = 1Q.5();

      try {
         if (var9 == 0) {
            return a<"Ý">(this, (long)Constants.cl<"c",6445>(), var2);
         }

         if (a<"Ý">(this, (long)Constants.cl<"c",6439>(), var2) != null) {
            return a<"Ý">(this, (long)Constants.cl<"c",6445>(), var2);
         }
      } catch (2Q var11) {
         throw a(var11);
      }

      ArrayList var10 = new ArrayList();
      a<"W">(a<"Ù">((long)Constants.cl<"c",6440>(), var2), this::0, (long)Constants.cl<"c",6441>(), var2);
      a<"W">(var10, a<"Â">(this::7, (long)Constants.cl<"c",6442>(), var2), (long)Constants.cl<"c",6443>(), var2);
      a<"O">(this, var10, (long)Constants.cl<"c",6444>(), var2);
      return a<"Ý">(this, (long)Constants.cl<"c",6445>(), var2);
   }

   public String _/* $VF was: 7*/(long var1, class_1299 var3) {
      var1 = a ^ var1;
      return a<"W">(a<"W">(var3, (long)Constants.cl<"c",6446>(), var1), (long)Constants.cl<"c",6447>(), var1);
   }

   public class_1799 _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",6448>()) & (long)Constants.cl<"c",6449>();
      a<"W">(this, new Object[]{var5}, (long)Constants.cl<"c",6450>(), var3);
      class_1792 var7 = (class_1792)a<"W">(a<"Ý">(this, (long)Constants.cl<"c",6451>(), var3), var1[0], (long)Constants.cl<"c",6452>(), var3);

      try {
         if (var7 != null) {
            return new class_1799(var7);
         }
      } catch (2Q var8) {
         throw a(var8);
      }

      return a<"Ù">((long)Constants.cl<"c",6453>(), var3);
   }

   public String _/* $VF was: 4*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      return a<"W">(a<"W">(a<"Ù">((long)Constants.cl<"c",6454>(), var3), var1[0], (long)Constants.cl<"c",6455>(), var3), (long)Constants.cl<"c",6456>(), var3);
   }

   public class_1299 _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return (class_1299)a<"W">(
         a<"Ù">((long)Constants.cl<"c",6457>(), var2), a<"Â">((String)var1[1], (long)Constants.cl<"c",6458>(), var2), (long)Constants.cl<"c",6459>(), var2
      );
   }

   @Override
   public Object _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      String var4 = (String)var1[1];
      long var5 = (var2 ^ (long)Constants.cl<"c",6460>()) & (long)Constants.cl<"c",6461>();
      return a<"W">(this, new Object[]{var5, var4}, (long)Constants.cl<"c",6462>(), var2);
   }

   @Override
   public String _/* $VF was: 0*/(long var1, Object var3) {
      long var4 = (var1 ^ (long)Constants.cl<"c",6463>()) & (long)Constants.cl<"c",6464>();
      return a<"W">(this, new Object[]{(class_1299)var3, var4}, (long)Constants.cl<"c",6465>(), var1);
   }

   @Override
   public class_1799 _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      long var5 = (var3 ^ (long)Constants.cl<"c",6466>()) & (long)Constants.cl<"c",6467>();
      return a<"W">(this, new Object[]{(class_1299)var1[1], var5}, (long)Constants.cl<"c",6468>(), var3);
   }

   @Override
   public String _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[1];
      long var5 = (var2 ^ (long)Constants.cl<"c",6469>()) & (long)Constants.cl<"c",6470>();
      return a<"W">(this, var5, (class_1299)var1[0], (long)Constants.cl<"c",6471>(), var2);
   }

   private void _/* $VF was: 0*/(int param1, long param2, List param4, class_1792 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: iload 1
      // 01: i2l
      // 02: bipush 32
      // 04: lshl
      // 05: lload 2
      // 06: bipush 32
      // 08: lshl
      // 09: bipush 32
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic dev/krypton/2w.a J
      // 10: lxor
      // 11: lstore 6
      // 13: invokestatic dev/krypton/1Q.5 ()I
      // 16: istore 8
      // 18: aload 5
      // 1a: iload 8
      // 1c: ifeq 35
      // 1f: instanceof net/minecraft/class_1826
      // 22: ifeq 9d
      // 25: goto 2c
      // 28: invokestatic dev/krypton/2w.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b: athrow
      // 2c: aload 5
      // 2e: goto 35
      // 31: invokestatic dev/krypton/2w.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34: athrow
      // 35: checkcast net/minecraft/class_1826
      // 38: astore 9
      // 3a: iload 8
      // 3c: aload 9
      // 3e: aload 5
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6472 ]
      // 43: lload 6
      // 45: invokedynamic W (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/2w.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6473 ]
      // 4d: lload 6
      // 4f: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/2w.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: astore 10
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6474 ]
      // 59: lload 2
      // 5a: lcmp
      // 5b: ifle 9c
      // 5e: ifeq 8e
      // 61: aload 10
      // 63: ifnull 9d
      // 66: goto 6d
      // 69: invokestatic dev/krypton/2w.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c: athrow
      // 6d: aload 0
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6475 ]
      // 71: lload 6
      // 73: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/2w.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 10
      // 7a: aload 5
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6476 ]
      // 7f: lload 6
      // 81: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/2w.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: pop
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/2w.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d: athrow
      // 8e: aload 4
      // 90: aload 10
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6477 ]
      // 95: lload 6
      // 97: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/2w.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: pop
      // 9d: return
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
               case 0 -> 57;
               case 1 -> 9;
               case 2 -> 41;
               case 3 -> 5;
               case 4 -> 46;
               case 5 -> 42;
               case 6 -> 19;
               case 7 -> 2;
               case 8 -> 44;
               case 9 -> 0;
               case 10 -> 14;
               case 11 -> 33;
               case 12 -> 43;
               case 13 -> 63;
               case 14 -> 11;
               case 15 -> 10;
               case 16 -> 39;
               case 17 -> 62;
               case 18 -> 15;
               case 19 -> 23;
               case 20 -> 45;
               case 21 -> 56;
               case 22 -> 16;
               case 23 -> 8;
               case 24 -> 49;
               case 25 -> 30;
               case 26 -> 36;
               case 27 -> 27;
               case 28 -> 18;
               case 29 -> 25;
               case 30 -> 24;
               case 31 -> 21;
               case 32 -> 6;
               case 33 -> 51;
               case 34 -> 58;
               case 35 -> 54;
               case 36 -> 29;
               case 37 -> 50;
               case 38 -> 3;
               case 39 -> 60;
               case 40 -> 35;
               case 41 -> 48;
               case 42 -> 52;
               case 43 -> 37;
               case 44 -> 13;
               case 45 -> 55;
               case 46 -> 38;
               case 47 -> 12;
               case 48 -> 4;
               case 49 -> 20;
               case 50 -> 32;
               case 51 -> 1;
               case 52 -> 53;
               case 53 -> 31;
               case 54 -> 34;
               case 55 -> 7;
               case 56 -> 17;
               case 57 -> 40;
               case 58 -> 59;
               case 59 -> 61;
               case 60 -> 26;
               case 61 -> 28;
               case 62 -> 22;
               default -> 47;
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
      b[0] = (String)Constants.cs<"c",5166>();
      var10000[1] = (String)Constants.cs<"c",5167>();
      var10000[2] = (String)Constants.cs<"c",5168>();
      var10000[3] = (String)Constants.cs<"c",5169>();
      var10000[4] = (String)Constants.cs<"c",5170>();
      var10000[5] = (String)Constants.cs<"c",5171>();
      var10000[6] = boolean.class;
      c[6] = (String)Constants.cs<"c",5172>();
      var10000[7] = (String)Constants.cs<"c",5173>();
      var10000[8] = (String)Constants.cs<"c",5174>();
      var10000[9] = (String)Constants.cs<"c",5175>();
      var10000[10] = (String)Constants.cs<"c",5176>();
      var10000[11] = (String)Constants.cs<"c",5177>();
      var10000[12] = (String)Constants.cs<"c",5178>();
      var10000[13] = (String)Constants.cs<"c",5179>();
      var10000[14] = long.class;
      c[14] = (String)Constants.cs<"c",5180>();
      var10000[15] = (String)Constants.cs<"c",5181>();
      var10000[16] = (String)Constants.cs<"c",5182>();
      var10000[17] = (String)Constants.cs<"c",5183>();
      var10000[18] = (String)Constants.cs<"c",5184>();
      var10000[19] = void.class;
      c[19] = (String)Constants.cs<"c",5185>();
      var10000[20] = (String)Constants.cs<"c",5186>();
      var10000[21] = (String)Constants.cs<"c",5187>();
      var10000[22] = (String)Constants.cs<"c",5188>();
      var10000[23] = (String)Constants.cs<"c",5189>();
      var10000[24] = (String)Constants.cs<"c",5190>();
      var10000[25] = (String)Constants.cs<"c",5191>();
      var10000[26] = (String)Constants.cs<"c",5192>();
      var10000[27] = (String)Constants.cs<"c",5193>();
      var10000[28] = (String)Constants.cs<"c",5194>();
      var10000[29] = (String)Constants.cs<"c",5195>();
      var10000[30] = (String)Constants.cs<"c",5196>();
      var10000[31] = (String)Constants.cs<"c",5197>();
      var10000[32] = (String)Constants.cs<"c",5198>();
      var10000[33] = (String)Constants.cs<"c",5199>();
      var10000[34] = (String)Constants.cs<"c",5200>();
      var10000[35] = (String)Constants.cs<"c",5201>();
      var10000[36] = (String)Constants.cs<"c",5202>();
      var10000[37] = (String)Constants.cs<"c",5203>();
      var10000[38] = (String)Constants.cs<"c",5204>();
      var10000[39] = (String)Constants.cs<"c",5205>();
      var10000[40] = (String)Constants.cs<"c",5206>();
      var10000[41] = (String)Constants.cs<"c",5207>();
      var10000[42] = (String)Constants.cs<"c",5208>();
      var10000[43] = (String)Constants.cs<"c",5209>();
      var10000[44] = (String)Constants.cs<"c",5210>();
      var10000[45] = (String)Constants.cs<"c",5211>();
      var10000[46] = (String)Constants.cs<"c",5212>();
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

            if (var12.getName().equals((String)Constants.cs<"c",5213>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5214>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",6478>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5215>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6479>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5216>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5217>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5218>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6480>(), 0L);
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
         if (var8 != 221 && var8 != 'O' && var8 != 217 && var8 != 224) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5219>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5220>()))
            .append((String)Constants.cs<"c",5221>())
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
            (String)Constants.cs<"c",5222>() + (String)Constants.cs<"c",5223>() + var1 + (String)Constants.cs<"c",5224>() + var2.toString(), var5
         );
      }
   }
}
