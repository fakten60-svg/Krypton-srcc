package dev.krypton;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_640;
import net.minecraft.class_745;
import org.jetbrains.annotations.Nullable;

public class 1 extends class_745 {
   private final UUID 2;
   @Nullable
   private class_640 6;
   private static 0Z[] 1;
   private static final long a = d.a(1135952782418431693L, 7017217765782840344L, MethodHandles.lookup().lookupClass()).a(38745856497945L);
   private static final Object[] b = new Object[56];
   private static final String[] c = new String[56];

   public _/* $VF was: 1*/(short var1, short var2, int var3, class_1657 var4, float var5, boolean var6) {
      long var7 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      super(a<"à">(class_310.method_1551(), (long)Constants.cl<"c",1612>(), var7), new GameProfile(UUID.randomUUID(), var4.method_5477().getString()));
      this.2 = a<"D">(var4, (long)Constants.cl<"c",1613>(), var7);
      a<"D">(
         this,
         a<"D">(var4, (long)Constants.cl<"c",1614>(), var7),
         a<"D">(var4, (long)Constants.cl<"c",1615>(), var7),
         a<"D">(var4, (long)Constants.cl<"c",1616>(), var7),
         (long)Constants.cl<"c",1617>(),
         var7
      );
      a<"D">(this, a<"D">(var4, (long)Constants.cl<"c",1618>(), var7), (long)Constants.cl<"c",1619>(), var7);
      a<"D">(this, a<"D">(var4, (long)Constants.cl<"c",1620>(), var7), (long)Constants.cl<"c",1621>(), var7);
      a<"Ò">(this, a<"D">(var4, (long)Constants.cl<"c",1622>(), var7), (long)Constants.cl<"c",1623>(), var7);
      0Z[] var10000 = 6();
      a<"Ò">(this, a<"D">(var4, (long)Constants.cl<"c",1624>(), var7), (long)Constants.cl<"c",1625>(), var7);
      a<"D">(this, a<"D">(var4, (long)Constants.cl<"c",1626>(), var7), (long)Constants.cl<"c",1627>(), var7);
      a<"Ò">(this, a<"D">(var4, (long)Constants.cl<"c",1628>(), var7), (long)Constants.cl<"c",1629>(), var7);
      a<"D">(this, a<"D">(var4, (long)Constants.cl<"c",1630>(), var7), (long)Constants.cl<"c",1631>(), var7);
      a<"Ò">(this, a<"D">(var4, (long)Constants.cl<"c",1632>(), var7), (long)Constants.cl<"c",1633>(), var7);
      a<"D">(this, a<"D">(var4, (long)Constants.cl<"c",1634>(), var7), (long)Constants.cl<"c",1635>(), var7);
      a<"D">(this, var5, (long)Constants.cl<"c",1636>(), var7);
      a<"D">(this, true, (long)Constants.cl<"c",1637>(), var7);
      0Z[] var9 = var10000;
      if (var6) {
         for (class_1304 var13 : a<"ß">((long)Constants.cl<"c",1638>(), var7)) {
            a<"D">(
               this,
               var13,
               a<"D">(a<"D">(var4, var13, (long)Constants.cl<"c",1639>(), var7), (long)Constants.cl<"c",1640>(), var7),
               (long)Constants.cl<"c",1641>(),
               var7
            );
            if (var9 == null) {
               break;
            }
         }
      }
   }

   public void _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      a<"D">(this, (long)Constants.cl<"c",1642>(), var2);
      a<"D">(a<"à">(a<"ß">((long)Constants.cl<"c",1643>(), var2), (long)Constants.cl<"c",1644>(), var2), this, (long)Constants.cl<"c",1645>(), var2);
   }

   public void _/* $VF was: 6*/(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/1.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 15: astore 4
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1646 ]
      // 1a: lload 2
      // 1b: invokedynamic ß (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 5
      // 22: aload 4
      // 24: ifnull 7d
      // 27: aload 5
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1647 ]
      // 2c: lload 2
      // 2d: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifnull 6a
      // 35: goto 3c
      // 38: invokestatic dev/krypton/1.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: aload 5
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1648 ]
      // 41: lload 2
      // 42: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 0
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1649 ]
      // 4b: lload 2
      // 4c: invokedynamic D (Ljava/lang/Object;JJ)I bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1650 ]
      // 54: lload 2
      // 55: invokedynamic s (JJ)Lnet/minecraft/class_1297$class_5529; bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1651 ]
      // 5d: lload 2
      // 5e: invokedynamic D (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: goto 6a
      // 66: invokestatic dev/krypton/1.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: aload 0
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1652 ]
      // 6e: lload 2
      // 6f: invokedynamic s (JJ)Lnet/minecraft/class_1297$class_5529; bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1653 ]
      // 77: lload 2
      // 78: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: return
   }

   @Nullable
   protected class_640 method_3123() {
      long var1 = a ^ (long)Constants.cl<"c",1654>();
      0Z[] var3 = 6();

      try {
         if (var3 == null) {
            return a<"à">(this, (long)Constants.cl<"c",1662>(), var1);
         }

         if (a<"à">(this, (long)Constants.cl<"c",1655>(), var1) != null) {
            return a<"à">(this, (long)Constants.cl<"c",1662>(), var1);
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      class_310 var4 = a<"ß">((long)Constants.cl<"c",1656>(), var1);

      try {
         if (a<"D">(var4, (long)Constants.cl<"c",1657>(), var1) != null) {
            a<"Ò">(
               this,
               a<"D">(
                  a<"D">(var4, (long)Constants.cl<"c",1658>(), var1), a<"à">(this, (long)Constants.cl<"c",1659>(), var1), (long)Constants.cl<"c",1660>(), var1
               ),
               (long)Constants.cl<"c",1661>(),
               var1
            );
         }
      } catch (2Q var5) {
         throw a(var5);
      }

      return a<"à">(this, (long)Constants.cl<"c",1662>(), var1);
   }

   public static void _/* $VF was: 1*/(0Z[] var0) {
      1 = var0;
   }

   public static 0Z[] _/* $VF was: 6*/() {
      return 1;
   }

   static {
      a.b804821ee8d998c32.a.init(1.class, 44);
      a();
      if (6() == null) {
         1(new 0Z[2]);
      }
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
               case 0 -> 7;
               case 1 -> 56;
               case 2 -> 19;
               case 3 -> 54;
               case 4 -> 48;
               case 5 -> 44;
               case 6 -> 33;
               case 7 -> 29;
               case 8 -> 41;
               case 9 -> 51;
               case 10 -> 46;
               case 11 -> 43;
               case 12 -> 9;
               case 13 -> 59;
               case 14 -> 30;
               case 15 -> 36;
               case 16 -> 2;
               case 17 -> 34;
               case 18 -> 45;
               case 19 -> 16;
               case 20 -> 26;
               case 21 -> 1;
               case 22 -> 22;
               case 23 -> 62;
               case 24 -> 49;
               case 25 -> 40;
               case 26 -> 21;
               case 27 -> 39;
               case 28 -> 4;
               case 29 -> 28;
               case 30 -> 60;
               case 31 -> 13;
               case 32 -> 61;
               case 33 -> 31;
               case 34 -> 6;
               case 35 -> 55;
               case 36 -> 18;
               case 37 -> 25;
               case 38 -> 11;
               case 39 -> 50;
               case 40 -> 14;
               case 41 -> 0;
               case 42 -> 35;
               case 43 -> 15;
               case 44 -> 20;
               case 45 -> 47;
               case 46 -> 53;
               case 47 -> 42;
               case 48 -> 17;
               case 49 -> 8;
               case 50 -> 57;
               case 51 -> 27;
               case 52 -> 5;
               case 53 -> 32;
               case 54 -> 10;
               case 55 -> 3;
               case 56 -> 37;
               case 57 -> 63;
               case 58 -> 38;
               case 59 -> 23;
               case 60 -> 24;
               case 61 -> 52;
               case 62 -> 12;
               default -> 58;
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
      b[0] = (String)Constants.cs<"c",1476>();
      var10000[1] = (String)Constants.cs<"c",1477>();
      var10000[2] = (String)Constants.cs<"c",1478>();
      var10000[3] = (String)Constants.cs<"c",1479>();
      var10000[4] = (String)Constants.cs<"c",1480>();
      var10000[5] = (String)Constants.cs<"c",1481>();
      var10000[6] = (String)Constants.cs<"c",1482>();
      var10000[7] = void.class;
      c[7] = (String)Constants.cs<"c",1483>();
      var10000[8] = float.class;
      c[8] = (String)Constants.cs<"c",1484>();
      var10000[9] = (String)Constants.cs<"c",1485>();
      var10000[10] = (String)Constants.cs<"c",1486>();
      var10000[11] = (String)Constants.cs<"c",1487>();
      var10000[12] = (String)Constants.cs<"c",1488>();
      var10000[13] = double.class;
      c[13] = (String)Constants.cs<"c",1489>();
      var10000[14] = (String)Constants.cs<"c",1490>();
      var10000[15] = boolean.class;
      c[15] = (String)Constants.cs<"c",1491>();
      var10000[16] = (String)Constants.cs<"c",1492>();
      var10000[17] = int.class;
      c[17] = (String)Constants.cs<"c",1493>();
      var10000[18] = (String)Constants.cs<"c",1494>();
      var10000[19] = (String)Constants.cs<"c",1495>();
      var10000[20] = (String)Constants.cs<"c",1496>();
      var10000[21] = (String)Constants.cs<"c",1497>();
      var10000[22] = (String)Constants.cs<"c",1498>();
      var10000[23] = (String)Constants.cs<"c",1499>();
      var10000[24] = (String)Constants.cs<"c",1500>();
      var10000[25] = (String)Constants.cs<"c",1501>();
      var10000[26] = (String)Constants.cs<"c",1502>();
      var10000[27] = (String)Constants.cs<"c",1503>();
      var10000[28] = (String)Constants.cs<"c",1504>();
      var10000[29] = (String)Constants.cs<"c",1505>();
      var10000[30] = (String)Constants.cs<"c",1506>();
      var10000[31] = (String)Constants.cs<"c",1507>();
      var10000[32] = (String)Constants.cs<"c",1508>();
      var10000[33] = (String)Constants.cs<"c",1509>();
      var10000[34] = (String)Constants.cs<"c",1510>();
      var10000[35] = (String)Constants.cs<"c",1511>();
      var10000[36] = (String)Constants.cs<"c",1512>();
      var10000[37] = (String)Constants.cs<"c",1513>();
      var10000[38] = (String)Constants.cs<"c",1514>();
      var10000[39] = (String)Constants.cs<"c",1515>();
      var10000[40] = (String)Constants.cs<"c",1516>();
      var10000[41] = (String)Constants.cs<"c",1517>();
      var10000[42] = (String)Constants.cs<"c",1518>();
      var10000[43] = (String)Constants.cs<"c",1519>();
      var10000[44] = (String)Constants.cs<"c",1520>();
      var10000[45] = (String)Constants.cs<"c",1521>();
      var10000[46] = (String)Constants.cs<"c",1522>();
      var10000[47] = (String)Constants.cs<"c",1523>();
      var10000[48] = (String)Constants.cs<"c",1524>();
      var10000[49] = (String)Constants.cs<"c",1525>();
      var10000[50] = (String)Constants.cs<"c",1526>();
      var10000[51] = (String)Constants.cs<"c",1527>();
      var10000[52] = (String)Constants.cs<"c",1528>();
      var10000[53] = (String)Constants.cs<"c",1529>();
      var10000[54] = (String)Constants.cs<"c",1530>();
      var10000[55] = (String)Constants.cs<"c",1531>();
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

            if (var12.getName().equals((String)Constants.cs<"c",1532>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1533>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",1663>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1534>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1664>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1535>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1536>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1537>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1665>(), 0L);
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
         if (var8 != 224 && var8 != 210 && var8 != 's' && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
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
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1538>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1539>()))
            .append((String)Constants.cs<"c",1540>())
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
            (String)Constants.cs<"c",1541>() + (String)Constants.cs<"c",1542>() + var1 + (String)Constants.cs<"c",1543>() + var2.toString(), var5
         );
      }
   }
}
