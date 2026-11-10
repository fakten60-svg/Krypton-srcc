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
import java.util.Iterator;
import java.util.List;

public class 95 {
   private static final long a = d.a(-6750685156720419870L, 5583301519185278407L, MethodHandles.lookup().lookupClass()).a(70751753802608L);
   private static final Object[] b = new Object[32];
   private static final String[] c = new String[32];

   private _5/* $VF was: 95*/() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static List _/* $VF was: 3*/(Object[] var0) {
      float var6 = (Float)var0[3];
      float var1 = (Float)var0[2];
      List var5 = (List)var0[1];
      long var2 = (Long)var0[4];
      var2 = a ^ var2;
      long var7 = (var2 ^ (long)Constants.cl<"c",47304>()) & (long)Constants.cl<"c",47305>();
      HashMap var10 = new HashMap();
      String[] var10000 = 2F.2();
      HashMap var11 = new HashMap();
      HashMap var12 = new HashMap();
      String[] var9 = var10000;
      Iterator var13 = a<"B">((List)var0[0], (long)Constants.cl<"c",47306>(), var2);

      while (true) {
         byte var36;
         if (a<"B">(var13, (long)Constants.cl<"c",47307>(), var2)) {
            var35 = (7n)a<"B">(var13, (long)Constants.cl<"c",47308>(), var2);
            if (var9 == null) {
               break;
            }

            7n var14 = var35;
            a<"B">(var10, a<"ç">(var14, (long)Constants.cl<"c",47309>(), var2), var14, (long)Constants.cl<"c",47310>(), var2);
            if (var9 != null) {
               continue;
            }

            var36 = 4;
            if (var2 <= (long)Constants.cl<"c",47311>()) {
               0Z.7(new String[4]);
               var13 = a<"B">(var5, (long)Constants.cl<"c",47312>(), var2);
               var36 = a<"B">(var13, (long)Constants.cl<"c",47313>(), var2);
            }
         } else {
            var13 = a<"B">(var5, (long)Constants.cl<"c",47312>(), var2);
            var36 = a<"B">(var13, (long)Constants.cl<"c",47313>(), var2);
         }

         if (var36 != 0) {
            var35 = (7n)a<"B">(var13, (long)Constants.cl<"c",47314>(), var2);
         } else {
            ArrayList var37 = new ArrayList(a<"B">(var5, (long)Constants.cl<"c",47317>(), var2));
            if ((long)Constants.cl<"c",47318>() >= var2) {
               ArrayList var28 = var37;
               Iterator var32 = a<"B">(var5, (long)Constants.cl<"c",47319>(), var2);

               label77:
               while (a<"B">(var32, (long)Constants.cl<"c",47320>(), var2)) {
                  7n var34 = (7n)a<"B">(var32, (long)Constants.cl<"c",47321>(), var2);
                  if ((long)Constants.cl<"c",47322>() <= var2) {
                     try {
                        if (var9 != null) {
                           continue;
                        }
                     } catch (2Q var19) {
                        throw a(var19);
                     }

                     if (var2 < (long)Constants.cl<"c",47325>()) {
                        break;
                     }
                  }

                  do {
                     try {
                        if (var9 == null) {
                           return var28;
                        }

                        Object[] var44 = new Object[]{null, null, null, null, null, null, var7};
                        var44[5] = var6;
                        var44[4] = var1;
                        var44[3] = var12;
                        var44[2] = var11;
                        var44[1] = var10;
                        var44[0] = var34;
                        a<"B">(var28, a<"ó">(var44, (long)Constants.cl<"c",47323>(), var2), (long)Constants.cl<"c",47324>(), var2);
                     } catch (2Q var20) {
                        throw a(var20);
                     }

                     try {
                        if (var9 != null) {
                           continue label77;
                        }
                     } catch (2Q var21) {
                        throw a(var21);
                     }
                  } while (var2 >= (long)Constants.cl<"c",47325>());
                  break;
               }

               return var28;
            }

            var35 = (7n)var37;
         }
         break;
      }

      while (true) {
         7n var29 = var35;
         a<"B">(var11, a<"ç">(var29, (long)Constants.cl<"c",47315>(), var2), var29, (long)Constants.cl<"c",47316>(), var2);
         if (var9 == null) {
            ArrayList var40 = new ArrayList(a<"B">(var5, (long)Constants.cl<"c",47317>(), var2));
            if ((long)Constants.cl<"c",47318>() >= var2) {
               ArrayList var27 = var40;
               Iterator var31 = a<"B">(var5, (long)Constants.cl<"c",47319>(), var2);

               label53:
               while (a<"B">(var31, (long)Constants.cl<"c",47320>(), var2)) {
                  7n var33 = (7n)a<"B">(var31, (long)Constants.cl<"c",47321>(), var2);
                  if ((long)Constants.cl<"c",47322>() <= var2) {
                     try {
                        if (var9 != null) {
                           continue;
                        }
                     } catch (2Q var18) {
                        throw a(var18);
                     }

                     if (var2 < (long)Constants.cl<"c",47325>()) {
                        break;
                     }
                  }

                  do {
                     try {
                        if (var9 == null) {
                           return var27;
                        }

                        Object[] var43 = new Object[]{null, null, null, null, null, null, var7};
                        var43[5] = var6;
                        var43[4] = var1;
                        var43[3] = var12;
                        var43[2] = var11;
                        var43[1] = var10;
                        var43[0] = var33;
                        a<"B">(var27, a<"ó">(var43, (long)Constants.cl<"c",47323>(), var2), (long)Constants.cl<"c",47324>(), var2);
                     } catch (2Q var17) {
                        throw a(var17);
                     }

                     try {
                        if (var9 != null) {
                           continue label53;
                        }
                     } catch (2Q var16) {
                        throw a(var16);
                     }
                  } while (var2 >= (long)Constants.cl<"c",47325>());
                  break;
               }

               return var27;
            }

            var35 = (7n)var40;
         } else if (a<"B">(var13, (long)Constants.cl<"c",47313>(), var2)) {
            var35 = (7n)a<"B">(var13, (long)Constants.cl<"c",47314>(), var2);
         } else {
            ArrayList var38 = new ArrayList(a<"B">(var5, (long)Constants.cl<"c",47317>(), var2));
            if ((long)Constants.cl<"c",47318>() >= var2) {
               ArrayList var26 = var38;
               Iterator var30 = a<"B">(var5, (long)Constants.cl<"c",47319>(), var2);

               label121:
               while (a<"B">(var30, (long)Constants.cl<"c",47320>(), var2)) {
                  7n var15 = (7n)a<"B">(var30, (long)Constants.cl<"c",47321>(), var2);
                  if ((long)Constants.cl<"c",47322>() <= var2) {
                     try {
                        if (var9 != null) {
                           continue;
                        }
                     } catch (2Q var22) {
                        throw a(var22);
                     }

                     if (var2 < (long)Constants.cl<"c",47325>()) {
                        break;
                     }
                  }

                  do {
                     try {
                        if (var9 == null) {
                           return var26;
                        }

                        Object[] var10009 = new Object[]{null, null, null, null, null, null, var7};
                        var10009[5] = var6;
                        var10009[4] = var1;
                        var10009[3] = var12;
                        var10009[2] = var11;
                        var10009[1] = var10;
                        var10009[0] = var15;
                        a<"B">(var26, a<"ó">(var10009, (long)Constants.cl<"c",47323>(), var2), (long)Constants.cl<"c",47324>(), var2);
                     } catch (2Q var23) {
                        throw a(var23);
                     }

                     try {
                        if (var9 != null) {
                           continue label121;
                        }
                     } catch (2Q var24) {
                        throw a(var24);
                     }
                  } while (var2 >= (long)Constants.cl<"c",47325>());
                  break;
               }

               return var26;
            }

            var35 = (7n)var38;
         }
      }
   }

   private static 7n _/* $VF was: 2*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/util/Map
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/util/Map
      // 00f: astore 4
      // 011: dup
      // 012: bipush 3
      // 013: aaload
      // 014: checkcast java/util/Map
      // 017: astore 6
      // 019: dup
      // 01a: bipush 0
      // 01b: aaload
      // 01c: checkcast dev/krypton/7n
      // 01f: astore 7
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 8
      // 02c: dup
      // 02d: bipush 5
      // 02e: aaload
      // 02f: checkcast java/lang/Float
      // 032: invokevirtual java/lang/Float.floatValue ()F
      // 035: fstore 1
      // 036: dup
      // 037: bipush 6
      // 039: aaload
      // 03a: checkcast java/lang/Long
      // 03d: invokevirtual java/lang/Long.longValue ()J
      // 040: lstore 2
      // 041: pop
      // 042: getstatic dev/krypton/95.a J
      // 045: lload 2
      // 046: lxor
      // 047: lstore 2
      // 048: lload 2
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47326 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47327 ]
      // 051: land
      // 052: lstore 9
      // 054: pop2
      // 055: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 058: astore 11
      // 05a: aload 6
      // 05c: aload 7
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47328 ]
      // 061: lload 2
      // 062: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47329 ]
      // 06a: lload 2
      // 06b: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: checkcast dev/krypton/7n
      // 073: astore 12
      // 075: aload 12
      // 077: aload 11
      // 079: ifnull 0a6
      // 07c: ifnull 08d
      // 07f: goto 086
      // 082: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085: athrow
      // 086: aload 12
      // 088: areturn
      // 089: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08c: athrow
      // 08d: aload 5
      // 08f: aload 7
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47330 ]
      // 094: lload 2
      // 095: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47331 ]
      // 09d: lload 2
      // 09e: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: checkcast dev/krypton/7n
      // 0a6: astore 13
      // 0a8: aload 7
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47332 ]
      // 0ad: lload 2
      // 0ae: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: fstore 14
      // 0b5: aload 7
      // 0b7: aload 11
      // 0b9: ifnull 45e
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47333 ]
      // 0bf: lload 2
      // 0c0: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifeq 429
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: aload 13
      // 0d1: aload 11
      // 0d3: ifnull 45e
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc: athrow
      // 0dd: ifnull 429
      // 0e0: goto 0e7
      // 0e3: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e6: athrow
      // 0e7: aload 13
      // 0e9: aload 11
      // 0eb: ifnull 45e
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47334 ]
      // 0f8: lload 2
      // 0f9: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifeq 429
      // 101: goto 108
      // 104: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 107: athrow
      // 108: aload 7
      // 10a: aload 11
      // 10c: ifnull 45e
      // 10f: goto 116
      // 112: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 115: athrow
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47335 ]
      // 119: lload 2
      // 11a: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 13
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47336 ]
      // 124: lload 2
      // 125: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: fsub
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47337 ]
      // 12e: lload 2
      // 12f: invokedynamic ó (FJJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 913 ]
      // 136: fcmpg
      // 137: ifge 429
      // 13a: goto 141
      // 13d: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 140: athrow
      // 141: aload 7
      // 143: aload 11
      // 145: ifnull 45e
      // 148: goto 14f
      // 14b: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14e: athrow
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47338 ]
      // 152: lload 2
      // 153: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 13
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47339 ]
      // 15d: lload 2
      // 15e: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: fsub
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47340 ]
      // 167: lload 2
      // 168: invokedynamic ó (FJJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 914 ]
      // 16f: fcmpg
      // 170: ifge 429
      // 173: goto 17a
      // 176: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 179: athrow
      // 17a: fload 8
      // 17c: aload 13
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47341 ]
      // 181: lload 2
      // 182: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: fsub
      // 188: aload 13
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47342 ]
      // 18d: lload 2
      // 18e: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: fsub
      // 194: fstore 15
      // 196: fload 15
      // 198: lload 2
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47343 ]
      // 19c: lcmp
      // 19d: ifgt 1bb
      // 1a0: aload 11
      // 1a2: ifnull 1bb
      // 1a5: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 915 ]
      // 1a7: fcmpl
      // 1a8: iflt 1eb
      // 1ab: goto 1b2
      // 1ae: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b1: athrow
      // 1b2: fload 15
      // 1b4: goto 1bb
      // 1b7: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ba: athrow
      // 1bb: aload 11
      // 1bd: ifnull 1e4
      // 1c0: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 916 ]
      // 1c2: fcmpg
      // 1c3: ifgt 1eb
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cc: athrow
      // 1cd: fload 1
      // 1ce: aload 7
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47344 ]
      // 1d3: lload 2
      // 1d4: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: fsub
      // 1da: fload 15
      // 1dc: fsub
      // 1dd: goto 1e4
      // 1e0: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e3: athrow
      // 1e4: fstore 14
      // 1e6: aload 11
      // 1e8: ifnonnull 403
      // 1eb: aconst_null
      // 1ec: astore 16
      // 1ee: aload 5
      // 1f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47345 ]
      // 1f3: lload 2
      // 1f4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47346 ]
      // 1fc: lload 2
      // 1fd: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: astore 17
      // 204: aload 17
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47347 ]
      // 209: lload 2
      // 20a: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ifeq 355
      // 212: aload 17
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47348 ]
      // 217: lload 2
      // 218: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: lload 2
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47349 ]
      // 221: lcmp
      // 222: ifge 383
      // 225: checkcast dev/krypton/7n
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47350 ]
      // 22b: lload 2
      // 22c: lcmp
      // 22d: iflt 386
      // 230: astore 18
      // 232: aload 4
      // 234: aload 18
      // 236: aload 11
      // 238: ifnull 371
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47351 ]
      // 23e: lload 2
      // 23f: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47352 ]
      // 247: lload 2
      // 248: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: aload 11
      // 24f: ifnull 28e
      // 252: goto 259
      // 255: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 258: athrow
      // 259: ifeq 204
      // 25c: goto 263
      // 25f: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 262: athrow
      // 263: aload 18
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47353 ]
      // 268: lload 2
      // 269: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: lload 2
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47354 ]
      // 272: lcmp
      // 273: ifge 2c5
      // 276: aload 11
      // 278: ifnull 2c5
      // 27b: aload 13
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47355 ]
      // 280: lload 2
      // 281: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: fcmpl
      // 287: goto 28e
      // 28a: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28d: athrow
      // 28e: ifge 204
      // 291: aload 18
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47356 ]
      // 296: lload 2
      // 297: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: lload 2
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47357 ]
      // 2a0: lcmp
      // 2a1: ifge 2ea
      // 2a4: aload 13
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47358 ]
      // 2a9: lload 2
      // 2aa: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aload 11
      // 2b1: ifnull 2e9
      // 2b4: fsub
      // 2b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47359 ]
      // 2b8: lload 2
      // 2b9: invokedynamic ó (FJJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: goto 2c5
      // 2c1: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c4: athrow
      // 2c5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 917 ]
      // 2c8: fcmpl
      // 2c9: ifle 2d3
      // 2cc: goto 204
      // 2cf: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d2: athrow
      // 2d3: aload 18
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47360 ]
      // 2d8: lload 2
      // 2d9: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: aload 18
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47361 ]
      // 2e3: lload 2
      // 2e4: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: fadd
      // 2ea: fstore 19
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47362 ]
      // 2ef: lload 2
      // 2f0: lcmp
      // 2f1: iflt 310
      // 2f4: fload 19
      // 2f6: aload 13
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47363 ]
      // 2fb: lload 2
      // 2fc: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 918 ]
      // 304: fadd
      // 305: fcmpl
      // 306: ifle 310
      // 309: goto 204
      // 30c: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30f: athrow
      // 310: aload 16
      // 312: aload 11
      // 314: ifnull 34e
      // 317: ifnull 345
      // 31a: goto 321
      // 31d: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 320: athrow
      // 321: fload 19
      // 323: aload 16
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47364 ]
      // 328: lload 2
      // 329: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: aload 16
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47365 ]
      // 333: lload 2
      // 334: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: fadd
      // 33a: fcmpl
      // 33b: ifle 350
      // 33e: goto 345
      // 341: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 344: athrow
      // 345: aload 18
      // 347: goto 34e
      // 34a: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34d: athrow
      // 34e: astore 16
      // 350: aload 11
      // 352: ifnonnull 204
      // 355: aload 16
      // 357: aload 11
      // 359: ifnull 3cd
      // 35c: ifnull 403
      // 35f: goto 366
      // 362: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 365: athrow
      // 366: aload 4
      // 368: aload 16
      // 36a: goto 371
      // 36d: invokestatic dev/krypton/95.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 370: athrow
      // 371: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47366 ]
      // 374: lload 2
      // 375: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47367 ]
      // 37d: lload 2
      // 37e: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: checkcast dev/krypton/7n
      // 386: aload 5
      // 388: aload 4
      // 38a: aload 6
      // 38c: fload 8
      // 38e: fload 1
      // 38f: lload 9
      // 391: bipush 7
      // 393: anewarray 4
      // 396: dup_x2
      // 397: dup_x2
      // 398: pop
      // 399: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39c: bipush 6
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x1
      // 3a1: swap
      // 3a2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a5: bipush 5
      // 3a6: swap
      // 3a7: aastore
      // 3a8: dup_x1
      // 3a9: swap
      // 3aa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ad: bipush 4
      // 3ae: swap
      // 3af: aastore
      // 3b0: dup_x1
      // 3b1: swap
      // 3b2: bipush 3
      // 3b3: swap
      // 3b4: aastore
      // 3b5: dup_x1
      // 3b6: swap
      // 3b7: bipush 2
      // 3b8: swap
      // 3b9: aastore
      // 3ba: dup_x1
      // 3bb: swap
      // 3bc: bipush 1
      // 3bd: swap
      // 3be: aastore
      // 3bf: dup_x1
      // 3c0: swap
      // 3c1: bipush 0
      // 3c2: swap
      // 3c3: aastore
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47368 ]
      // 3c7: lload 2
      // 3c8: invokedynamic ó (Ljava/lang/Object;JJ)Ldev/krypton/7n; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: astore 17
      // 3cf: fload 14
      // 3d1: aload 17
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47369 ]
      // 3d6: lload 2
      // 3d7: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: aload 17
      // 3de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47370 ]
      // 3e1: lload 2
      // 3e2: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: fadd
      // 3e8: aload 16
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47371 ]
      // 3ed: lload 2
      // 3ee: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: fsub
      // 3f4: aload 16
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47372 ]
      // 3f9: lload 2
      // 3fa: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: fsub
      // 400: fadd
      // 401: fstore 14
      // 403: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 919 ]
      // 406: fload 14
      // 408: fload 1
      // 409: aload 7
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47373 ]
      // 40e: lload 2
      // 40f: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: fsub
      // 415: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47374 ]
      // 418: lload 2
      // 419: invokedynamic ó (FFJJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47375 ]
      // 421: lload 2
      // 422: invokedynamic ó (FFJJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: fstore 14
      // 429: new dev/krypton/7n
      // 42c: dup
      // 42d: aload 7
      // 42f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47376 ]
      // 432: lload 2
      // 433: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: fload 14
      // 43a: aload 7
      // 43c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47377 ]
      // 43f: lload 2
      // 440: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: aload 7
      // 447: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47378 ]
      // 44a: lload 2
      // 44b: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: aload 7
      // 452: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47379 ]
      // 455: lload 2
      // 456: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: invokespecial dev/krypton/7n.<init> (Ljava/lang/String;FFFZ)V
      // 45e: astore 15
      // 460: aload 6
      // 462: aload 7
      // 464: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47380 ]
      // 467: lload 2
      // 468: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46d: aload 15
      // 46f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47381 ]
      // 472: lload 2
      // 473: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/95.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: pop
      // 479: aload 15
      // 47b: areturn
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
               case 0 -> 40;
               case 1 -> 52;
               case 2 -> 26;
               case 3 -> 4;
               case 4 -> 47;
               case 5 -> 24;
               case 6 -> 28;
               case 7 -> 49;
               case 8 -> 13;
               case 9 -> 63;
               case 10 -> 46;
               case 11 -> 17;
               case 12 -> 50;
               case 13 -> 9;
               case 14 -> 21;
               case 15 -> 0;
               case 16 -> 45;
               case 17 -> 11;
               case 18 -> 62;
               case 19 -> 58;
               case 20 -> 43;
               case 21 -> 19;
               case 22 -> 60;
               case 23 -> 61;
               case 24 -> 2;
               case 25 -> 5;
               case 26 -> 39;
               case 27 -> 37;
               case 28 -> 27;
               case 29 -> 16;
               case 30 -> 57;
               case 31 -> 6;
               case 32 -> 56;
               case 33 -> 34;
               case 34 -> 42;
               case 35 -> 29;
               case 36 -> 14;
               case 37 -> 51;
               case 38 -> 1;
               case 39 -> 22;
               case 40 -> 3;
               case 41 -> 53;
               case 42 -> 7;
               case 43 -> 15;
               case 44 -> 10;
               case 45 -> 59;
               case 46 -> 44;
               case 47 -> 25;
               case 48 -> 30;
               case 49 -> 36;
               case 50 -> 48;
               case 51 -> 31;
               case 52 -> 55;
               case 53 -> 33;
               case 54 -> 32;
               case 55 -> 38;
               case 56 -> 12;
               case 57 -> 20;
               case 58 -> 18;
               case 59 -> 35;
               case 60 -> 41;
               case 61 -> 54;
               case 62 -> 23;
               default -> 8;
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
      b[0] = (String)Constants.cs<"c",29071>();
      var10000[1] = float.class;
      c[1] = (String)Constants.cs<"c",29072>();
      var10000[2] = (String)Constants.cs<"c",29073>();
      var10000[3] = (String)Constants.cs<"c",29074>();
      var10000[4] = (String)Constants.cs<"c",29075>();
      var10000[5] = boolean.class;
      c[5] = (String)Constants.cs<"c",29076>();
      var10000[6] = (String)Constants.cs<"c",29077>();
      var10000[7] = (String)Constants.cs<"c",29078>();
      var10000[8] = (String)Constants.cs<"c",29079>();
      var10000[9] = (String)Constants.cs<"c",29080>();
      var10000[10] = (String)Constants.cs<"c",29081>();
      var10000[11] = (String)Constants.cs<"c",29082>();
      var10000[12] = int.class;
      c[12] = (String)Constants.cs<"c",29083>();
      var10000[13] = (String)Constants.cs<"c",29084>();
      var10000[14] = (String)Constants.cs<"c",29085>();
      var10000[15] = (String)Constants.cs<"c",29086>();
      var10000[16] = (String)Constants.cs<"c",29087>();
      var10000[17] = (String)Constants.cs<"c",29088>();
      var10000[18] = (String)Constants.cs<"c",29089>();
      var10000[19] = (String)Constants.cs<"c",29090>();
      var10000[20] = (String)Constants.cs<"c",29091>();
      var10000[21] = (String)Constants.cs<"c",29092>();
      var10000[22] = (String)Constants.cs<"c",29093>();
      var10000[23] = (String)Constants.cs<"c",29094>();
      var10000[24] = (String)Constants.cs<"c",29095>();
      var10000[25] = (String)Constants.cs<"c",29096>();
      var10000[26] = (String)Constants.cs<"c",29097>();
      var10000[27] = (String)Constants.cs<"c",29098>();
      var10000[28] = (String)Constants.cs<"c",29099>();
      var10000[29] = (String)Constants.cs<"c",29100>();
      var10000[30] = (String)Constants.cs<"c",29101>();
      var10000[31] = (String)Constants.cs<"c",29102>();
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

            if (var12.getName().equals((String)Constants.cs<"c",29103>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29104>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47382>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29105>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47383>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29106>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29107>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29108>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47384>(), 0L);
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
         if (var8 != 231 && var8 != 194 && var8 != 239 && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29109>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29110>()))
            .append((String)Constants.cs<"c",29111>())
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
            (String)Constants.cs<"c",29112>() + (String)Constants.cs<"c",29113>() + var1 + (String)Constants.cs<"c",29114>() + var2.toString(), var5
         );
      }
   }
}
