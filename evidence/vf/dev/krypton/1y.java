package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class 1Y implements 76 {
   final 6a 5;
   private static final long a = d.a(5168195191721197258L, 4918562590411875643L, MethodHandles.lookup().lookupClass()).a(125599262071604L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   _Y/* $VF was: 1Y*/(6a var1) {
      this.5 = var1;
   }

   @Override
   public void _/* $VF was: 0*/(19 param1, long param2, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1Y.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3213 ]
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3214 ]
      // 0f: lxor
      // 10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3215 ]
      // 13: land
      // 14: lstore 8
      // 16: dup2
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3216 ]
      // 1a: lxor
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3217 ]
      // 1e: land
      // 1f: lstore 10
      // 21: pop2
      // 22: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 25: astore 12
      // 27: aload 0
      // 28: aload 12
      // 2a: ifnonnull 62
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3218 ]
      // 30: lload 6
      // 32: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/6a; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: lload 8
      // 39: bipush 1
      // 3a: anewarray 4
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 0
      // 44: swap
      // 45: aastore
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3219 ]
      // 49: lload 6
      // 4b: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifeq a0
      // 53: goto 5a
      // 56: invokestatic dev/krypton/1Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59: athrow
      // 5a: aload 0
      // 5b: goto 62
      // 5e: invokestatic dev/krypton/1Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61: athrow
      // 62: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3220 ]
      // 65: lload 6
      // 67: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/6a; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: lload 10
      // 6e: aload 1
      // 6f: lload 2
      // 70: lload 4
      // 72: bipush 4
      // 73: anewarray 4
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 3
      // 7d: swap
      // 7e: aastore
      // 7f: dup_x2
      // 80: dup_x2
      // 81: pop
      // 82: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 85: bipush 2
      // 86: swap
      // 87: aastore
      // 88: dup_x1
      // 89: swap
      // 8a: bipush 1
      // 8b: swap
      // 8c: aastore
      // 8d: dup_x2
      // 8e: dup_x2
      // 8f: pop
      // 90: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3221 ]
      // 99: lload 6
      // 9b: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: return
   }

   @Override
   public void _/* $VF was: 3*/(6e param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1Y.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3222 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3223 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3224 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3225 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3226 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 23: astore 8
      // 25: aload 0
      // 26: aload 8
      // 28: ifnonnull 5e
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3227 ]
      // 2e: lload 2
      // 2f: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/6a; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: lload 4
      // 36: bipush 1
      // 37: anewarray 4
      // 3a: dup_x2
      // 3b: dup_x2
      // 3c: pop
      // 3d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40: bipush 0
      // 41: swap
      // 42: aastore
      // 43: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3228 ]
      // 46: lload 2
      // 47: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq 8e
      // 4f: goto 56
      // 52: invokestatic dev/krypton/1Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55: athrow
      // 56: aload 0
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/1Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d: athrow
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3229 ]
      // 61: lload 2
      // 62: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/6a; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3230 ]
      // 6a: lload 2
      // 6b: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/3v; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: lload 6
      // 72: aload 1
      // 73: bipush 2
      // 74: anewarray 4
      // 77: dup_x1
      // 78: swap
      // 79: bipush 1
      // 7a: swap
      // 7b: aastore
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3231 ]
      // 88: lload 2
      // 89: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: return
   }

   @Override
   public void _/* $VF was: 2*/() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1Y.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3232 ]
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3233 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3234 ]
      // 11: land
      // 12: lstore 3
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3235 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3236 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: pop2
      // 1f: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 22: astore 7
      // 24: aload 0
      // 25: aload 7
      // 27: ifnonnull 5c
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3237 ]
      // 2d: lload 1
      // 2e: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/6a; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: lload 3
      // 34: bipush 1
      // 35: anewarray 4
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3238 ]
      // 44: lload 1
      // 45: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ifeq 7d
      // 4d: goto 54
      // 50: invokestatic dev/krypton/1Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53: athrow
      // 54: aload 0
      // 55: goto 5c
      // 58: invokestatic dev/krypton/1Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5b: athrow
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3239 ]
      // 5f: lload 1
      // 60: invokedynamic Ã (Ljava/lang/Object;JJ)Ldev/krypton/6a; bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: lload 5
      // 67: bipush 1
      // 68: anewarray 4
      // 6b: dup_x2
      // 6c: dup_x2
      // 6d: pop
      // 6e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 71: bipush 0
      // 72: swap
      // 73: aastore
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3240 ]
      // 77: lload 1
      // 78: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: return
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
               case 0 -> 34;
               case 1 -> 24;
               case 2 -> 16;
               case 3 -> 30;
               case 4 -> 43;
               case 5 -> 6;
               case 6 -> 57;
               case 7 -> 62;
               case 8 -> 35;
               case 9 -> 25;
               case 10 -> 47;
               case 11 -> 61;
               case 12 -> 46;
               case 13 -> 11;
               case 14 -> 51;
               case 15 -> 53;
               case 16 -> 44;
               case 17 -> 8;
               case 18 -> 59;
               case 19 -> 14;
               case 20 -> 19;
               case 21 -> 23;
               case 22 -> 13;
               case 23 -> 29;
               case 24 -> 32;
               case 25 -> 41;
               case 26 -> 4;
               case 27 -> 54;
               case 28 -> 38;
               case 29 -> 22;
               case 30 -> 63;
               case 31 -> 26;
               case 32 -> 15;
               case 33 -> 52;
               case 34 -> 42;
               case 35 -> 33;
               case 36 -> 21;
               case 37 -> 12;
               case 38 -> 0;
               case 39 -> 28;
               case 40 -> 58;
               case 41 -> 48;
               case 42 -> 17;
               case 43 -> 18;
               case 44 -> 7;
               case 45 -> 37;
               case 46 -> 55;
               case 47 -> 9;
               case 48 -> 50;
               case 49 -> 49;
               case 50 -> 20;
               case 51 -> 3;
               case 52 -> 40;
               case 53 -> 36;
               case 54 -> 10;
               case 55 -> 60;
               case 56 -> 31;
               case 57 -> 56;
               case 58 -> 1;
               case 59 -> 2;
               case 60 -> 27;
               case 61 -> 5;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",2583>();
      var10000[1] = (String)Constants.cs<"c",2584>();
      var10000[2] = void.class;
      c[2] = (String)Constants.cs<"c",2585>();
      var10000[3] = (String)Constants.cs<"c",2586>();
      var10000[4] = (String)Constants.cs<"c",2587>();
      var10000[5] = (String)Constants.cs<"c",2588>();
      var10000[6] = boolean.class;
      c[6] = (String)Constants.cs<"c",2589>();
      var10000[7] = (String)Constants.cs<"c",2590>();
      var10000[8] = (String)Constants.cs<"c",2591>();
      var10000[9] = (String)Constants.cs<"c",2592>();
      var10000[10] = (String)Constants.cs<"c",2593>();
      var10000[11] = (String)Constants.cs<"c",2594>();
      var10000[12] = (String)Constants.cs<"c",2595>();
      var10000[13] = (String)Constants.cs<"c",2596>();
      var10000[14] = (String)Constants.cs<"c",2597>();
      var10000[15] = (String)Constants.cs<"c",2598>();
      var10000[16] = (String)Constants.cs<"c",2599>();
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

            if (var12.getName().equals((String)Constants.cs<"c",2600>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2601>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",3241>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2602>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3242>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2603>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2604>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2605>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3243>(), 0L);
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
         if (var8 != 195 && var8 != 165 && var8 != 232 && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2606>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2607>()))
            .append((String)Constants.cs<"c",2608>())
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
            (String)Constants.cs<"c",2609>() + (String)Constants.cs<"c",2610>() + var1 + (String)Constants.cs<"c",2611>() + var2.toString(), var5
         );
      }
   }
}
