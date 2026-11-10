package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class 4x extends 4q {
   private final 7J 3;
   private final Set 4;
   private Set 2;
   private static final long b = dev.krypton.d.a(-7018432787918748114L, -458251667778784604L, MethodHandles.lookup().lookupClass()).a(185242611120202L);
   private static final Object[] g = new Object[45];
   private static final String[] h = new String[45];

   public _x/* $VF was: 4x*/(int var1, 7J var2, Set var3, long var4) {
      var4 = b ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",21618>()) & (long)Constants.cl<"c",21619>();
      super(var1, var6);
      this.3 = var2;
      b<"Ç">(this, new HashSet(var3), (long)Constants.cl<"c",21620>(), var4);
      this.4 = new HashSet(var3);
   }

   public 7J _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return b<"¢">(this, (long)Constants.cl<"c",21621>(), var2);
   }

   public Set _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return b<"¢">(this, (long)Constants.cl<"c",21622>(), var2);
   }

   public void _/* $VF was: 1*/(long var1, Set var3) {
      var1 = b ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",21623>()) & (long)Constants.cl<"c",21624>();
      b<"Ç">(this, new HashSet(var3), (long)Constants.cl<"c",21625>(), var1);
      b<"l">(this, new Object[]{var4}, (long)Constants.cl<"c",21626>(), var1);
   }

   public Set _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return b<"¢">(this, (long)Constants.cl<"c",21627>(), var2);
   }

   @Override
   public void _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = var3 << 16 | (long)var2 << 48 >>> 48;
      long var7 = (var5 ^ (long)Constants.cl<"c",21628>()) & (long)Constants.cl<"c",21629>();
      b<"Ç">(this, new HashSet(b<"¢">(this, (long)Constants.cl<"c",21630>(), var5)), (long)Constants.cl<"c",21631>(), var5);
      b<"l">(this, new Object[]{var7}, (long)Constants.cl<"c",21632>(), var5);
   }

   @Override
   public boolean _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return b<"¢">(this, (long)Constants.cl<"c",21633>(), var2).equals(b<"¢">(this, (long)Constants.cl<"c",21634>(), var2));
   }

   protected List _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",21635>()) & (long)Constants.cl<"c",21636>();
      Stream var10000 = b<"l">(b<"¢">(this, (long)Constants.cl<"c",21637>(), var2), (long)Constants.cl<"c",21638>(), var2);
      7J var10001 = b<"¢">(this, (long)Constants.cl<"c",21639>(), var2);
      b<"h">(var10001, (long)Constants.cl<"c",21640>(), var2);
      return b<"l">(
         b<"l">(b<"l">(var10000, var10001::0, (long)Constants.cl<"c",21641>(), var2), (long)Constants.cl<"c",21642>(), var2),
         (long)Constants.cl<"c",21643>(),
         var2
      );
   }

   protected void _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/1Q
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 5
      // 01e: pop
      // 01f: getstatic dev/krypton/4x.b J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21644 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21645 ]
      // 02e: land
      // 02f: lstore 6
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21646 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21647 ]
      // 039: land
      // 03a: lstore 8
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21648 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21649 ]
      // 044: land
      // 045: lstore 10
      // 047: pop2
      // 048: aload 0
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21650 ]
      // 04c: lload 2
      // 04d: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21651 ]
      // 055: lload 2
      // 056: invokedynamic l (Ljava/lang/Object;JJ)V bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: invokestatic dev/krypton/1Q.5 ()I
      // 05e: bipush 0
      // 05f: istore 13
      // 061: istore 12
      // 063: iload 13
      // 065: iload 5
      // 067: if_icmpge 0fa
      // 06a: aload 0
      // 06b: lload 2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21652 ]
      // 06f: lcmp
      // 070: ifge 0ba
      // 073: iload 12
      // 075: ifeq 103
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21653 ]
      // 07b: lload 2
      // 07c: invokedynamic ¢ (Ljava/lang/Object;JJ)Ldev/krypton/7J; bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 4
      // 083: lload 6
      // 085: bipush 1
      // 086: anewarray 88
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21654 ]
      // 095: lload 2
      // 096: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: lload 8
      // 09d: dup2_x1
      // 09e: pop2
      // 09f: bipush 2
      // 0a0: anewarray 88
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: bipush 1
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x2
      // 0a9: dup_x2
      // 0aa: pop
      // 0ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ae: bipush 0
      // 0af: swap
      // 0b0: aastore
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21655 ]
      // 0b4: lload 2
      // 0b5: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: astore 14
      // 0bc: iload 12
      // 0be: lload 2
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21656 ]
      // 0c2: lcmp
      // 0c3: ifge 0f7
      // 0c6: ifeq 0f5
      // 0c9: aload 14
      // 0cb: ifnull 0f2
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/4x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21657 ]
      // 0d9: lload 2
      // 0da: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 14
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21658 ]
      // 0e4: lload 2
      // 0e5: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: pop
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/4x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f1: athrow
      // 0f2: iinc 13 1
      // 0f5: iload 12
      // 0f7: ifne 063
      // 0fa: lload 2
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21659 ]
      // 0fe: lcmp
      // 0ff: ifge 11b
      // 102: aload 0
      // 103: lload 10
      // 105: bipush 1
      // 106: anewarray 88
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21660 ]
      // 115: lload 2
      // 116: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: return
   }

   @Override
   public native void _/* $VF was: 3*/(Object[] var1);

   @Override
   public native void _/* $VF was: 9*/(Object[] var1);

   static {
      a.b804821ee8d998c32.a.init(4x.class, 190);
      b();
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 31;
               case 2 -> 45;
               case 3 -> 19;
               case 4 -> 18;
               case 5 -> 63;
               case 6 -> 24;
               case 7 -> 5;
               case 8 -> 44;
               case 9 -> 53;
               case 10 -> 40;
               case 11 -> 42;
               case 12 -> 27;
               case 13 -> 41;
               case 14 -> 54;
               case 15 -> 62;
               case 16 -> 26;
               case 17 -> 58;
               case 18 -> 21;
               case 19 -> 57;
               case 20 -> 50;
               case 21 -> 14;
               case 22 -> 61;
               case 23 -> 8;
               case 24 -> 13;
               case 25 -> 51;
               case 26 -> 56;
               case 27 -> 48;
               case 28 -> 6;
               case 29 -> 10;
               case 30 -> 49;
               case 31 -> 38;
               case 32 -> 23;
               case 33 -> 59;
               case 34 -> 37;
               case 35 -> 34;
               case 36 -> 1;
               case 37 -> 47;
               case 38 -> 33;
               case 39 -> 0;
               case 40 -> 3;
               case 41 -> 30;
               case 42 -> 12;
               case 43 -> 15;
               case 44 -> 28;
               case 45 -> 36;
               case 46 -> 17;
               case 47 -> 4;
               case 48 -> 11;
               case 49 -> 16;
               case 50 -> 2;
               case 51 -> 22;
               case 52 -> 46;
               case 53 -> 9;
               case 54 -> 60;
               case 55 -> 32;
               case 56 -> 43;
               case 57 -> 25;
               case 58 -> 39;
               case 59 -> 35;
               case 60 -> 7;
               case 61 -> 55;
               case 62 -> 52;
               default -> 29;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = g;
      g[0] = (String)Constants.cs<"c",12508>();
      var10000[1] = (String)Constants.cs<"c",12509>();
      var10000[2] = void.class;
      h[2] = (String)Constants.cs<"c",12510>();
      var10000[3] = (String)Constants.cs<"c",12511>();
      var10000[4] = (String)Constants.cs<"c",12512>();
      var10000[5] = (String)Constants.cs<"c",12513>();
      var10000[6] = (String)Constants.cs<"c",12514>();
      var10000[7] = boolean.class;
      h[7] = (String)Constants.cs<"c",12515>();
      var10000[8] = (String)Constants.cs<"c",12516>();
      var10000[9] = (String)Constants.cs<"c",12517>();
      var10000[10] = int.class;
      h[10] = (String)Constants.cs<"c",12518>();
      var10000[11] = (String)Constants.cs<"c",12519>();
      var10000[12] = (String)Constants.cs<"c",12520>();
      var10000[13] = (String)Constants.cs<"c",12521>();
      var10000[14] = (String)Constants.cs<"c",12522>();
      var10000[15] = (String)Constants.cs<"c",12523>();
      var10000[16] = (String)Constants.cs<"c",12524>();
      var10000[17] = (String)Constants.cs<"c",12525>();
      var10000[18] = (String)Constants.cs<"c",12526>();
      var10000[19] = (String)Constants.cs<"c",12527>();
      var10000[20] = (String)Constants.cs<"c",12528>();
      var10000[21] = (String)Constants.cs<"c",12529>();
      var10000[22] = (String)Constants.cs<"c",12530>();
      var10000[23] = (String)Constants.cs<"c",12531>();
      var10000[24] = (String)Constants.cs<"c",12532>();
      var10000[25] = (String)Constants.cs<"c",12533>();
      var10000[26] = (String)Constants.cs<"c",12534>();
      var10000[27] = (String)Constants.cs<"c",12535>();
      var10000[28] = (String)Constants.cs<"c",12536>();
      var10000[29] = (String)Constants.cs<"c",12537>();
      var10000[30] = (String)Constants.cs<"c",12538>();
      var10000[31] = (String)Constants.cs<"c",12539>();
      var10000[32] = (String)Constants.cs<"c",12540>();
      var10000[33] = (String)Constants.cs<"c",12541>();
      var10000[34] = (String)Constants.cs<"c",12542>();
      var10000[35] = (String)Constants.cs<"c",12543>();
      var10000[36] = (String)Constants.cs<"c",12544>();
      var10000[37] = (String)Constants.cs<"c",12545>();
      var10000[38] = (String)Constants.cs<"c",12546>();
      var10000[39] = (String)Constants.cs<"c",12547>();
      var10000[40] = (String)Constants.cs<"c",12548>();
      var10000[41] = (String)Constants.cs<"c",12549>();
      var10000[42] = (String)Constants.cs<"c",12550>();
      var10000[43] = (String)Constants.cs<"c",12551>();
      var10000[44] = (String)Constants.cs<"c",12552>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",12553>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12554>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",21661>(), 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",12555>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21662>(), 0L);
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
                     g[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",12556>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12557>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12558>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21663>(), 0L);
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
         if (var8 != 162 && var8 != 199 && var8 != 163 && var8 != 239) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12559>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12560>()))
            .append((String)Constants.cs<"c",12561>())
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",12562>() + (String)Constants.cs<"c",12563>() + var1 + (String)Constants.cs<"c",12564>() + var2.toString(), var5
         );
      }
   }
}
