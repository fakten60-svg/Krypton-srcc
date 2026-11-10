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

public class 50 extends 5u {
   private static final long b = dev.krypton.d.a(2890727496797156944L, -197651661684480788L, MethodHandles.lookup().lookupClass()).a(52764972981704L);
   private static final long c;
   private static final Object[] d = new Object[62];
   private static final String[] e = new String[62];

   public _0/* $VF was: 50*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",21686>()) & (long)Constants.cl<"c",21687>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 5*/(2i param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/50.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21688 ]
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 00b: astore 4
      // 00d: aload 1
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21689 ]
      // 011: lload 2
      // 012: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: astore 6
      // 019: aload 6
      // 01b: aload 4
      // 01d: ifnull 036
      // 020: instanceof net/minecraft/class_2885
      // 023: ifeq 040
      // 026: goto 02d
      // 029: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 02c: athrow
      // 02d: aload 6
      // 02f: goto 036
      // 032: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 035: athrow
      // 036: checkcast net/minecraft/class_2885
      // 039: astore 5
      // 03b: aload 4
      // 03d: ifnonnull 045
      // 040: return
      // 041: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 044: athrow
      // 045: aload 0
      // 046: aload 4
      // 048: ifnull 06f
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21690 ]
      // 04e: lload 2
      // 04f: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21691 ]
      // 057: lload 2
      // 058: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifnull 0ad
      // 060: goto 067
      // 063: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 066: athrow
      // 067: aload 0
      // 068: goto 06f
      // 06b: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06e: athrow
      // 06f: aload 4
      // 071: ifnull 098
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21692 ]
      // 077: lload 2
      // 078: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21693 ]
      // 080: lload 2
      // 081: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ifnull 0ad
      // 089: goto 090
      // 08c: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08f: athrow
      // 090: aload 0
      // 091: goto 098
      // 094: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 097: athrow
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21694 ]
      // 09b: lload 2
      // 09c: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21695 ]
      // 0a4: lload 2
      // 0a5: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ifeq 0b2
      // 0ad: return
      // 0ae: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: aload 5
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21696 ]
      // 0b7: lload 2
      // 0b8: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21697 ]
      // 0c0: lload 2
      // 0c1: invokedynamic Ö (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: if_acmpne 0ef
      // 0c9: aload 0
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21698 ]
      // 0cd: lload 2
      // 0ce: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21699 ]
      // 0d6: lload 2
      // 0d7: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21700 ]
      // 0df: lload 2
      // 0e0: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ifeq 0f4
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: return
      // 0f0: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: aload 5
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21701 ]
      // 0f9: lload 2
      // 0fa: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21702 ]
      // 102: lload 2
      // 103: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: astore 6
      // 10a: aload 0
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21703 ]
      // 10e: lload 2
      // 10f: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21704 ]
      // 117: lload 2
      // 118: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: aload 6
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21705 ]
      // 122: lload 2
      // 123: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: astore 7
      // 12a: aload 7
      // 12c: aload 4
      // 12e: ifnull 156
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21706 ]
      // 134: lload 2
      // 135: invokedynamic Ö (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21707 ]
      // 13d: lload 2
      // 13e: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ifeq 177
      // 146: goto 14d
      // 149: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14c: athrow
      // 14d: aload 7
      // 14f: goto 156
      // 152: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 155: athrow
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21708 ]
      // 159: lload 2
      // 15a: invokedynamic Ö (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21709 ]
      // 162: lload 2
      // 163: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: checkcast java/lang/Integer
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21710 ]
      // 16e: lload 2
      // 16f: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ifne 17c
      // 177: return
      // 178: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17b: athrow
      // 17c: aload 0
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21711 ]
      // 180: lload 2
      // 181: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21712 ]
      // 189: lload 2
      // 18a: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21713 ]
      // 192: lload 2
      // 193: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: astore 8
      // 19a: aload 0
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21714 ]
      // 19e: lload 2
      // 19f: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21715 ]
      // 1a7: lload 2
      // 1a8: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21716 ]
      // 1b0: lload 2
      // 1b1: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: astore 9
      // 1b8: aload 0
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21717 ]
      // 1bc: lload 2
      // 1bd: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21718 ]
      // 1c5: lload 2
      // 1c6: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21719 ]
      // 1ce: lload 2
      // 1cf: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 4
      // 1d6: ifnull 252
      // 1d9: ifeq 226
      // 1dc: goto 1e3
      // 1df: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e2: athrow
      // 1e3: aload 8
      // 1e5: aload 4
      // 1e7: ifnull 20d
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f0: athrow
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21720 ]
      // 1f4: lload 2
      // 1f5: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ifeq 225
      // 1fd: goto 204
      // 200: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 203: athrow
      // 204: aload 9
      // 206: goto 20d
      // 209: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 20c: athrow
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21721 ]
      // 210: lload 2
      // 211: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: aload 4
      // 218: ifnull 252
      // 21b: ifne 226
      // 21e: goto 225
      // 221: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 224: athrow
      // 225: return
      // 226: aload 7
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21722 ]
      // 22b: lload 2
      // 22c: invokedynamic Ö (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21723 ]
      // 234: lload 2
      // 235: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: aload 4
      // 23c: ifnull 2eb
      // 23f: checkcast java/lang/Integer
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21724 ]
      // 245: lload 2
      // 246: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: goto 252
      // 24e: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 251: athrow
      // 252: bipush 4
      // 253: if_icmpge 2af
      // 256: aload 8
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21725 ]
      // 25b: lload 2
      // 25c: invokedynamic Ö (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 4
      // 263: ifnull 29e
      // 266: goto 26d
      // 269: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26c: athrow
      // 26d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21726 ]
      // 270: lload 2
      // 271: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ifne 2aa
      // 279: goto 280
      // 27c: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27f: athrow
      // 280: aload 9
      // 282: aload 4
      // 284: ifnull 2eb
      // 287: goto 28e
      // 28a: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28d: athrow
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21727 ]
      // 291: lload 2
      // 292: invokedynamic Ö (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: goto 29e
      // 29a: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29d: athrow
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21728 ]
      // 2a1: lload 2
      // 2a2: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ifeq 2af
      // 2aa: return
      // 2ab: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ae: athrow
      // 2af: aload 0
      // 2b0: aload 4
      // 2b2: ifnull 300
      // 2b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21729 ]
      // 2b8: lload 2
      // 2b9: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21730 ]
      // 2c1: lload 2
      // 2c2: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21731 ]
      // 2ca: lload 2
      // 2cb: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_12205; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21732 ]
      // 2d3: lload 2
      // 2d4: invokedynamic Ö (JJ)Lnet/minecraft/class_12197; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: aload 6
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21733 ]
      // 2de: lload 2
      // 2df: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: goto 2eb
      // 2e7: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ea: athrow
      // 2eb: checkcast java/lang/Boolean
      // 2ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21734 ]
      // 2f1: lload 2
      // 2f2: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ifeq 2ff
      // 2fa: return
      // 2fb: invokestatic dev/krypton/50.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fe: athrow
      // 2ff: aload 0
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21735 ]
      // 303: lload 2
      // 304: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21736 ]
      // 30c: lload 2
      // 30d: invokedynamic è (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: aload 6
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21737 ]
      // 317: lload 2
      // 318: invokedynamic Ö (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21738 ]
      // 320: lload 2
      // 321: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21739 ]
      // 329: lload 2
      // 32a: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/50.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: pop
      // 330: return
   }

   static {
      a.b804821ee8d998c32.a.init(50.class, 26);
      b();
      long var0 = b ^ 18879945304942L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2763529385445658014L;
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
      c = var7;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 36;
               case 2 -> 52;
               case 3 -> 8;
               case 4 -> 16;
               case 5 -> 1;
               case 6 -> 10;
               case 7 -> 48;
               case 8 -> 47;
               case 9 -> 29;
               case 10 -> 45;
               case 11 -> 37;
               case 12 -> 53;
               case 13 -> 56;
               case 14 -> 50;
               case 15 -> 4;
               case 16 -> 49;
               case 17 -> 27;
               case 18 -> 14;
               case 19 -> 2;
               case 20 -> 9;
               case 21 -> 55;
               case 22 -> 60;
               case 23 -> 3;
               case 24 -> 32;
               case 25 -> 59;
               case 26 -> 22;
               case 27 -> 44;
               case 28 -> 17;
               case 29 -> 23;
               case 30 -> 54;
               case 31 -> 62;
               case 32 -> 39;
               case 33 -> 31;
               case 34 -> 19;
               case 35 -> 58;
               case 36 -> 41;
               case 37 -> 20;
               case 38 -> 0;
               case 39 -> 57;
               case 40 -> 25;
               case 41 -> 21;
               case 42 -> 18;
               case 43 -> 51;
               case 44 -> 11;
               case 45 -> 40;
               case 46 -> 43;
               case 47 -> 34;
               case 48 -> 26;
               case 49 -> 46;
               case 50 -> 24;
               case 51 -> 63;
               case 52 -> 12;
               case 53 -> 33;
               case 54 -> 5;
               case 55 -> 35;
               case 56 -> 6;
               case 57 -> 7;
               case 58 -> 42;
               case 59 -> 38;
               case 60 -> 28;
               case 61 -> 15;
               case 62 -> 13;
               default -> 30;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",12606>();
      var10000[1] = (String)Constants.cs<"c",12607>();
      var10000[2] = (String)Constants.cs<"c",12608>();
      var10000[3] = (String)Constants.cs<"c",12609>();
      var10000[4] = (String)Constants.cs<"c",12610>();
      var10000[5] = (String)Constants.cs<"c",12611>();
      var10000[6] = boolean.class;
      e[6] = (String)Constants.cs<"c",12612>();
      var10000[7] = (String)Constants.cs<"c",12613>();
      var10000[8] = (String)Constants.cs<"c",12614>();
      var10000[9] = (String)Constants.cs<"c",12615>();
      var10000[10] = (String)Constants.cs<"c",12616>();
      var10000[11] = (String)Constants.cs<"c",12617>();
      var10000[12] = (String)Constants.cs<"c",12618>();
      var10000[13] = (String)Constants.cs<"c",12619>();
      var10000[14] = (String)Constants.cs<"c",12620>();
      var10000[15] = (String)Constants.cs<"c",12621>();
      var10000[16] = (String)Constants.cs<"c",12622>();
      var10000[17] = (String)Constants.cs<"c",12623>();
      var10000[18] = (String)Constants.cs<"c",12624>();
      var10000[19] = (String)Constants.cs<"c",12625>();
      var10000[20] = (String)Constants.cs<"c",12626>();
      var10000[21] = int.class;
      e[21] = (String)Constants.cs<"c",12627>();
      var10000[22] = (String)Constants.cs<"c",12628>();
      var10000[23] = (String)Constants.cs<"c",12629>();
      var10000[24] = (String)Constants.cs<"c",12630>();
      var10000[25] = (String)Constants.cs<"c",12631>();
      var10000[26] = (String)Constants.cs<"c",12632>();
      var10000[27] = (String)Constants.cs<"c",12633>();
      var10000[28] = (String)Constants.cs<"c",12634>();
      var10000[29] = (String)Constants.cs<"c",12635>();
      var10000[30] = void.class;
      e[30] = (String)Constants.cs<"c",12636>();
      var10000[31] = (String)Constants.cs<"c",12637>();
      var10000[32] = (String)Constants.cs<"c",12638>();
      var10000[33] = (String)Constants.cs<"c",12639>();
      var10000[34] = (String)Constants.cs<"c",12640>();
      var10000[35] = (String)Constants.cs<"c",12641>();
      var10000[36] = (String)Constants.cs<"c",12642>();
      var10000[37] = (String)Constants.cs<"c",12643>();
      var10000[38] = (String)Constants.cs<"c",12644>();
      var10000[39] = (String)Constants.cs<"c",12645>();
      var10000[40] = (String)Constants.cs<"c",12646>();
      var10000[41] = (String)Constants.cs<"c",12647>();
      var10000[42] = (String)Constants.cs<"c",12648>();
      var10000[43] = (String)Constants.cs<"c",12649>();
      var10000[44] = (String)Constants.cs<"c",12650>();
      var10000[45] = (String)Constants.cs<"c",12651>();
      var10000[46] = (String)Constants.cs<"c",12652>();
      var10000[47] = (String)Constants.cs<"c",12653>();
      var10000[48] = (String)Constants.cs<"c",12654>();
      var10000[49] = (String)Constants.cs<"c",12655>();
      var10000[50] = (String)Constants.cs<"c",12656>();
      var10000[51] = (String)Constants.cs<"c",12657>();
      var10000[52] = (String)Constants.cs<"c",12658>();
      var10000[53] = (String)Constants.cs<"c",12659>();
      var10000[54] = (String)Constants.cs<"c",12660>();
      var10000[55] = (String)Constants.cs<"c",12661>();
      var10000[56] = (String)Constants.cs<"c",12662>();
      var10000[57] = (String)Constants.cs<"c",12663>();
      var10000[58] = (String)Constants.cs<"c",12664>();
      var10000[59] = (String)Constants.cs<"c",12665>();
      var10000[60] = (String)Constants.cs<"c",12666>();
      var10000[61] = (String)Constants.cs<"c",12667>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static native Field d(Class var0, String var1, Class var2);

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",12668>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12669>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",21740>(), 0L);
            }
         }
      }
   }

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",12670>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21741>(), 0L);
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
                     d[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",12671>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12672>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12673>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21742>(), 0L);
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
         if (var8 != 232 && var8 != 'e' && var8 != 214 && var8 != 'W') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12674>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12675>()))
            .append((String)Constants.cs<"c",12676>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",12677>() + (String)Constants.cs<"c",12678>() + var1 + (String)Constants.cs<"c",12679>() + var2.toString(), var5
         );
      }
   }
}
