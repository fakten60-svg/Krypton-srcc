package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1268;
import net.minecraft.class_243;
import net.minecraft.class_2824.class_5908;

public class 9H implements class_5908 {
   final 6h 1;
   private static final long a = d.a(-3519999479674421551L, 3497286048009474431L, MethodHandles.lookup().lookupClass()).a(92632624084110L);
   private static final Object[] b = new Object[25];
   private static final String[] c = new String[25];

   _H/* $VF was: 9H*/(6h var1) {
      this.1 = var1;
   }

   public void method_34219(class_1268 var1) {
   }

   public void method_34220(class_1268 var1, class_243 var2) {
   }

   public void method_34218() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/9H.a J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47467 ]
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47468 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47469 ]
      // 011: land
      // 012: lstore 3
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47470 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47471 ]
      // 01b: land
      // 01c: lstore 5
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47472 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47473 ]
      // 026: land
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47474 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47475 ]
      // 031: land
      // 032: lstore 9
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47476 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47477 ]
      // 03c: land
      // 03d: dup2
      // 03e: bipush 48
      // 040: lushr
      // 041: l2i
      // 042: istore 11
      // 044: dup2
      // 045: bipush 16
      // 047: lshl
      // 048: bipush 48
      // 04a: lushr
      // 04b: l2i
      // 04c: istore 12
      // 04e: dup2
      // 04f: bipush 32
      // 051: lshl
      // 052: bipush 32
      // 054: lushr
      // 055: l2i
      // 056: istore 13
      // 058: pop2
      // 059: pop2
      // 05a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 05d: astore 15
      // 05f: aload 0
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47478 ]
      // 063: lload 1
      // 064: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/6h; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: aload 15
      // 06b: ifnonnull 1ac
      // 06e: astore 14
      // 070: iload 11
      // 072: i2s
      // 073: aload 14
      // 075: iload 12
      // 077: i2c
      // 078: iload 13
      // 07a: bipush 4
      // 07b: anewarray 4
      // 07e: dup_x1
      // 07f: swap
      // 080: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 083: bipush 3
      // 084: swap
      // 085: aastore
      // 086: dup_x1
      // 087: swap
      // 088: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08b: bipush 2
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: bipush 1
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47479 ]
      // 09e: lload 1
      // 09f: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47480 ]
      // 0a7: lload 1
      // 0a8: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ifnull 19b
      // 0b0: aload 0
      // 0b1: aload 15
      // 0b3: ifnonnull 1a3
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bc: athrow
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47481 ]
      // 0c0: lload 1
      // 0c1: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/6h; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: lload 3
      // 0c7: dup2_x1
      // 0c8: pop2
      // 0c9: bipush 2
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47482 ]
      // 0de: lload 1
      // 0df: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47483 ]
      // 0e7: lload 1
      // 0e8: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47484 ]
      // 0f0: lload 1
      // 0f1: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47485 ]
      // 0f9: lload 1
      // 0fa: invokedynamic Ñ (JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: if_acmpne 19b
      // 102: goto 109
      // 105: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 108: athrow
      // 109: aload 0
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47486 ]
      // 10d: lload 1
      // 10e: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/6h; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: lload 7
      // 115: bipush 2
      // 116: anewarray 4
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 1
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47487 ]
      // 12a: lload 1
      // 12b: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47488 ]
      // 133: lload 1
      // 134: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: checkcast net/minecraft/class_3966
      // 13c: astore 17
      // 13e: aload 17
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47489 ]
      // 143: lload 1
      // 144: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: astore 19
      // 14b: aload 19
      // 14d: aload 15
      // 14f: ifnonnull 168
      // 152: instanceof net/minecraft/class_1657
      // 155: ifeq 196
      // 158: goto 15f
      // 15b: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15e: athrow
      // 15f: aload 19
      // 161: goto 168
      // 164: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 167: athrow
      // 168: checkcast net/minecraft/class_1657
      // 16b: astore 18
      // 16d: aload 0
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47490 ]
      // 171: lload 1
      // 172: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/6h; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: lload 5
      // 179: aload 18
      // 17b: bipush 2
      // 17c: anewarray 4
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47491 ]
      // 190: lload 1
      // 191: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 15
      // 198: ifnull 21f
      // 19b: aload 0
      // 19c: goto 1a3
      // 19f: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a2: athrow
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47492 ]
      // 1a6: lload 1
      // 1a7: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/6h; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: lload 9
      // 1ae: bipush 2
      // 1af: anewarray 4
      // 1b2: dup_x2
      // 1b3: dup_x2
      // 1b4: pop
      // 1b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b8: bipush 1
      // 1b9: swap
      // 1ba: aastore
      // 1bb: dup_x1
      // 1bc: swap
      // 1bd: bipush 0
      // 1be: swap
      // 1bf: aastore
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47493 ]
      // 1c3: lload 1
      // 1c4: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47494 ]
      // 1cc: lload 1
      // 1cd: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: astore 17
      // 1d4: aload 17
      // 1d6: aload 15
      // 1d8: ifnonnull 1f1
      // 1db: instanceof net/minecraft/class_1657
      // 1de: ifeq 21f
      // 1e1: goto 1e8
      // 1e4: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e7: athrow
      // 1e8: aload 17
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/9H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f0: athrow
      // 1f1: checkcast net/minecraft/class_1657
      // 1f4: astore 16
      // 1f6: aload 0
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47495 ]
      // 1fa: lload 1
      // 1fb: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/6h; bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: lload 5
      // 202: aload 16
      // 204: bipush 2
      // 205: anewarray 4
      // 208: dup_x1
      // 209: swap
      // 20a: bipush 1
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 213: bipush 0
      // 214: swap
      // 215: aastore
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47496 ]
      // 219: lload 1
      // 21a: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: return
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
               case 0 -> 55;
               case 1 -> 20;
               case 2 -> 40;
               case 3 -> 15;
               case 4 -> 32;
               case 5 -> 60;
               case 6 -> 1;
               case 7 -> 10;
               case 8 -> 63;
               case 9 -> 59;
               case 10 -> 53;
               case 11 -> 51;
               case 12 -> 18;
               case 13 -> 6;
               case 14 -> 8;
               case 15 -> 23;
               case 16 -> 47;
               case 17 -> 52;
               case 18 -> 56;
               case 19 -> 33;
               case 20 -> 46;
               case 21 -> 30;
               case 22 -> 37;
               case 23 -> 41;
               case 24 -> 42;
               case 25 -> 57;
               case 26 -> 17;
               case 27 -> 7;
               case 28 -> 16;
               case 29 -> 43;
               case 30 -> 49;
               case 31 -> 25;
               case 32 -> 31;
               case 33 -> 38;
               case 34 -> 50;
               case 35 -> 58;
               case 36 -> 44;
               case 37 -> 28;
               case 38 -> 21;
               case 39 -> 45;
               case 40 -> 22;
               case 41 -> 14;
               case 42 -> 48;
               case 43 -> 9;
               case 44 -> 27;
               case 45 -> 0;
               case 46 -> 39;
               case 47 -> 34;
               case 48 -> 13;
               case 49 -> 12;
               case 50 -> 11;
               case 51 -> 5;
               case 52 -> 36;
               case 53 -> 35;
               case 54 -> 61;
               case 55 -> 2;
               case 56 -> 4;
               case 57 -> 19;
               case 58 -> 62;
               case 59 -> 26;
               case 60 -> 54;
               case 61 -> 29;
               case 62 -> 24;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",29242>();
      var10000[1] = (String)Constants.cs<"c",29243>();
      var10000[2] = (String)Constants.cs<"c",29244>();
      var10000[3] = (String)Constants.cs<"c",29245>();
      var10000[4] = (String)Constants.cs<"c",29246>();
      var10000[5] = (String)Constants.cs<"c",29247>();
      var10000[6] = void.class;
      c[6] = (String)Constants.cs<"c",29248>();
      var10000[7] = (String)Constants.cs<"c",29249>();
      var10000[8] = (String)Constants.cs<"c",29250>();
      var10000[9] = (String)Constants.cs<"c",29251>();
      var10000[10] = (String)Constants.cs<"c",29252>();
      var10000[11] = (String)Constants.cs<"c",29253>();
      var10000[12] = (String)Constants.cs<"c",29254>();
      var10000[13] = (String)Constants.cs<"c",29255>();
      var10000[14] = (String)Constants.cs<"c",29256>();
      var10000[15] = (String)Constants.cs<"c",29257>();
      var10000[16] = (String)Constants.cs<"c",29258>();
      var10000[17] = (String)Constants.cs<"c",29259>();
      var10000[18] = (String)Constants.cs<"c",29260>();
      var10000[19] = (String)Constants.cs<"c",29261>();
      var10000[20] = (String)Constants.cs<"c",29262>();
      var10000[21] = (String)Constants.cs<"c",29263>();
      var10000[22] = (String)Constants.cs<"c",29264>();
      var10000[23] = (String)Constants.cs<"c",29265>();
      var10000[24] = (String)Constants.cs<"c",29266>();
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

            if (var12.getName().equals((String)Constants.cs<"c",29267>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29268>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47497>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29269>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47498>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29270>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29271>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29272>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47499>(), 0L);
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
         if (var8 != 'g' && var8 != 249 && var8 != 209 && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29273>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29274>()))
            .append((String)Constants.cs<"c",29275>())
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
            (String)Constants.cs<"c",29276>() + (String)Constants.cs<"c",29277>() + var1 + (String)Constants.cs<"c",29278>() + var2.toString(), var5
         );
      }
   }
}
