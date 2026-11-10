package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 8o extends 0L {
   private final 4e 5;
   private int 0;
   private int 4;
   private int 7;
   private static final long a = dev.krypton.d.a(6180953019499535389L, -2505581579133018598L, MethodHandles.lookup().lookupClass()).a(259329595333067L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[76];
   private static final String[] k = new String[76];

   public _o/* $VF was: 8o*/(5M var1, long var2, 4q var4, int var5) {
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",46706>()) & (long)Constants.cl<"c",46707>();
      super(var1, var4, var6, var5);
      this.5 = (4e)var4;
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] var1) {
      3h var4 = (3h)var1[0];
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      long var5 = (Long)var1[3];
      long var7 = (var5 ^ (long)Constants.cl<"c",46708>()) & (long)Constants.cl<"c",46709>();
      long var9 = (var5 ^ (long)Constants.cl<"c",46710>()) & (long)Constants.cl<"c",46711>();
      long var11 = (var5 ^ (long)Constants.cl<"c",46712>()) & (long)Constants.cl<"c",46713>();
      long var13 = (var5 ^ (long)Constants.cl<"c",46714>()) & (long)Constants.cl<"c",46715>();
      long var15 = (var5 ^ (long)Constants.cl<"c",46716>()) & (long)Constants.cl<"c",46717>();
      long var17 = (var5 ^ (long)Constants.cl<"c",46718>()) & (long)Constants.cl<"c",46719>();
      long var19 = (var5 ^ (long)Constants.cl<"c",46720>()) & (long)Constants.cl<"c",46721>();
      long var21 = (var5 ^ (long)Constants.cl<"c",46722>()) & (long)Constants.cl<"c",46723>();
      long var23 = (var5 ^ (long)Constants.cl<"c",46724>()) & (long)Constants.cl<"c",46725>();
      long var25 = (var5 ^ (long)Constants.cl<"c",46726>()) & (long)Constants.cl<"c",46727>();
      long var27 = (var5 ^ (long)Constants.cl<"c",46728>()) & (long)Constants.cl<"c",46729>();
      long var29 = (var5 ^ (long)Constants.cl<"c",46730>()) & (long)Constants.cl<"c",46731>();
      long var31 = (var5 ^ (long)Constants.cl<"c",46732>()) & (long)Constants.cl<"c",46733>();
      long var33 = (var5 ^ (long)Constants.cl<"c",46734>()) & (long)Constants.cl<"c",46735>();
      long var35 = (var5 ^ (long)Constants.cl<"c",46736>()) & (long)Constants.cl<"c",46737>();

      3h var10000;
      2l var10001;
      label17: {
         try {
            c<"Ê">(
               this,
               (int)c<"D">(
                  c<"Î">(this, new Object[]{var27}, (long)Constants.cl<"c",46738>(), var5) * (double)Constants.cd<"c",2644>(),
                  c<"D">(
                     (double)Constants.cd<"c",2645>(),
                     c<"Î">(
                           var4,
                           new Object[]{
                              var13,
                              c<"Î">(
                                 c<"Î">(c<"µ">(this, (long)Constants.cl<"c",46739>(), var5), new Object[]{var21}, (long)Constants.cl<"c",46740>(), var5),
                                 (long)Constants.cl<"c",46741>(),
                                 var5
                              )
                           },
                           (long)Constants.cl<"c",46742>(),
                           var5
                        )
                        + (double)Constants.cd<"c",2646>(),
                     (long)Constants.cl<"c",46743>(),
                     var5
                  ),
                  (long)Constants.cl<"c",46744>(),
                  var5
               ),
               (long)Constants.cl<"c",46745>(),
               var5
            );
            c<"Ê">(
               this,
               c<"Î">(this, new Object[]{var17}, (long)Constants.cl<"c",46746>(), var5)
                  + c<"Î">(this, new Object[]{var27}, (long)Constants.cl<"c",46747>(), var5)
                  - c<"µ">(this, (long)Constants.cl<"c",46748>(), var5)
                  - a<"j">((int)Constants.ci<"c",5486>(), (long)Constants.cl<"c",46749>() ^ var5),
               (long)Constants.cl<"c",46750>(),
               var5
            );
            c<"Ê">(
               this,
               c<"Î">(this, new Object[]{var29}, (long)Constants.cl<"c",46751>(), var5)
                  + (
                        c<"Î">(this, new Object[]{var35}, (long)Constants.cl<"c",46752>(), var5)
                           - a<"j">((int)Constants.ci<"c",5487>(), (long)Constants.cl<"c",46753>() ^ var5)
                     )
                     / 2,
               (long)Constants.cl<"c",46754>(),
               var5
            );
            var10000 = var4;
            double var10003 = var2;
            Object[] var10006 = new Object[]{null, null, (double)var3};
            var10006[1] = var10003;
            var10006[0] = var11;
            if (c<"Î">(this, var10006, (long)Constants.cl<"c",46755>(), var5)) {
               var10001 = c<"D">(new Object[]{var33}, (long)Constants.cl<"c",46756>(), var5);
               break label17;
            }
         } catch (2Q var37) {
            throw a(var37);
         }

         var10001 = c<"D">(new Object[]{var25}, (long)Constants.cl<"c",46757>(), var5);
      }

      double var10002 = c<"µ">(this, (long)Constants.cl<"c",46758>(), var5);
      double var10004 = c<"µ">(this, (long)Constants.cl<"c",46759>(), var5);
      double var10005 = c<"µ">(this, (long)Constants.cl<"c",46760>(), var5) + c<"µ">(this, (long)Constants.cl<"c",46761>(), var5);
      double var49 = c<"µ">(this, (long)Constants.cl<"c",46762>(), var5) + a<"j">((int)Constants.ci<"c",5488>(), (long)Constants.cl<"c",46763>() ^ var5);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)Constants.cd<"c",2647>()};
      var10009[5] = var49;
      var10009[4] = var10005;
      var10009[3] = var10004;
      var10009[2] = var31;
      var10009[1] = var10002;
      var10009[0] = var10001;
      c<"Î">(var10000, var10009, (long)Constants.cl<"c",46764>(), var5);
      Object[] var50 = new Object[]{
         null,
         c<"Î">(this, new Object[]{var15}, (long)Constants.cl<"c",46765>(), var5),
         (double)(
            c<"µ">(this, (long)Constants.cl<"c",46766>(), var5)
               - c<"Î">(this, new Object[]{var17}, (long)Constants.cl<"c",46767>(), var5)
               - a<"j">((int)Constants.ci<"c",5489>(), (long)Constants.cl<"c",46768>() ^ var5)
         )
      };
      var50[0] = var23;
      String var38 = c<"Î">(var4, var50, (long)Constants.cl<"c",46769>(), var5);
      var10002 = c<"Î">(this, new Object[]{var17}, (long)Constants.cl<"c",46770>(), var5)
         + a<"j">((int)Constants.ci<"c",5490>(), (long)Constants.cl<"c",46771>() ^ var5);
      double var44 = c<"Î">(this, new Object[]{var29}, (long)Constants.cl<"c",46772>(), var5)
         + (c<"Î">(this, new Object[]{var35}, (long)Constants.cl<"c",46773>(), var5) - c<"Î">(var4, new Object[]{var7}, (long)Constants.cl<"c",46774>(), var5))
            / (double)Constants.cd<"c",2648>();
      Object[] var10007 = new Object[]{null, null, null, var9, c<"ÿ">((long)Constants.cl<"c",46775>(), var5)};
      var10007[2] = var44;
      var10007[1] = var10002;
      var10007[0] = var38;
      c<"Î">(var4, var10007, (long)Constants.cl<"c",46776>(), var5);
      Object[] var51 = new Object[]{
         null,
         c<"Î">(
            c<"Î">(c<"µ">(this, (long)Constants.cl<"c",46777>(), var5), new Object[]{var21}, (long)Constants.cl<"c",46778>(), var5),
            (long)Constants.cl<"c",46779>(),
            var5
         ),
         (double)(c<"µ">(this, (long)Constants.cl<"c",46780>(), var5) - a<"j">((int)Constants.ci<"c",5491>(), (long)Constants.cl<"c",46781>() ^ var5))
      };
      var51[0] = var23;
      String var39 = c<"Î">(var4, var51, (long)Constants.cl<"c",46782>(), var5);
      var10002 = c<"µ">(this, (long)Constants.cl<"c",46783>(), var5) + a<"j">((int)Constants.ci<"c",5492>(), (long)Constants.cl<"c",46784>() ^ var5);
      var44 = c<"Î">(this, new Object[]{var29}, (long)Constants.cl<"c",46785>(), var5)
         + (c<"Î">(this, new Object[]{var35}, (long)Constants.cl<"c",46786>(), var5) - c<"Î">(var4, new Object[]{var7}, (long)Constants.cl<"c",46787>(), var5))
            / (double)Constants.cd<"c",2649>();
      var10007 = new Object[]{null, null, null, var9, c<"µ">(this, (long)Constants.cl<"c",46788>(), var5)};
      var10007[2] = var44;
      var10007[1] = var10002;
      var10007[0] = var39;
      c<"Î">(var4, var10007, (long)Constants.cl<"c",46789>(), var5);
      double var40 = c<"µ">(this, (long)Constants.cl<"c",46790>(), var5)
         + c<"µ">(this, (long)Constants.cl<"c",46791>(), var5)
         - a<"j">((int)Constants.ci<"c",5493>(), (long)Constants.cl<"c",46792>() ^ var5);
      var10002 = c<"µ">(this, (long)Constants.cl<"c",46793>(), var5) + a<"j">((int)Constants.ci<"c",5494>(), (long)Constants.cl<"c",46794>() ^ var5);
      var44 = c<"µ">(this, (long)Constants.cl<"c",46795>(), var5)
         + c<"µ">(this, (long)Constants.cl<"c",46796>(), var5)
         - a<"j">((int)Constants.ci<"c",5495>(), (long)Constants.cl<"c",46797>() ^ var5);
      var10004 = c<"µ">(this, (long)Constants.cl<"c",46798>(), var5) + a<"j">((int)Constants.ci<"c",5496>(), (long)Constants.cl<"c",46799>() ^ var5);
      var10005 = c<"µ">(this, (long)Constants.cl<"c",46800>(), var5)
         + c<"µ">(this, (long)Constants.cl<"c",46801>(), var5)
         - a<"j">((int)Constants.ci<"c",5497>(), (long)Constants.cl<"c",46802>() ^ var5);
      var49 = c<"µ">(this, (long)Constants.cl<"c",46803>(), var5) + a<"j">((int)Constants.ci<"c",5498>(), (long)Constants.cl<"c",46804>() ^ var5);
      Object[] var10010 = new Object[]{null, null, null, null, null, null, c<"ÿ">((long)Constants.cl<"c",46805>(), var5), var19};
      var10010[5] = var49;
      var10010[4] = var10005;
      var10010[3] = var10004;
      var10010[2] = var44;
      var10010[1] = var10002;
      var10010[0] = var40;
      c<"Î">(var4, var10010, (long)Constants.cl<"c",46806>(), var5);
   }

   @Override
   public void _L/* $VF was: 6L*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_11908
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46807 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46808 ]
      // 01d: land
      // 01e: dup2
      // 01f: bipush 16
      // 021: lushr
      // 022: lstore 5
      // 024: dup2
      // 025: bipush 48
      // 027: lshl
      // 028: bipush 48
      // 02a: lushr
      // 02b: l2i
      // 02c: istore 7
      // 02e: pop2
      // 02f: dup2
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46809 ]
      // 033: lxor
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46810 ]
      // 037: land
      // 038: lstore 8
      // 03a: dup2
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46811 ]
      // 03e: lxor
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46812 ]
      // 042: land
      // 043: lstore 10
      // 045: pop2
      // 046: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 049: astore 12
      // 04b: aload 0
      // 04c: aload 12
      // 04e: ifnull 06c
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46813 ]
      // 054: lload 2
      // 055: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ifeq 095
      // 05d: goto 064
      // 060: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 063: athrow
      // 064: aload 0
      // 065: goto 06c
      // 068: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06b: athrow
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46814 ]
      // 06f: lload 2
      // 070: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/5M; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46815 ]
      // 078: lload 2
      // 079: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: lload 2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46816 ]
      // 082: lcmp
      // 083: ifgt 0b5
      // 086: aload 12
      // 088: ifnull 0b5
      // 08b: ifne 096
      // 08e: goto 095
      // 091: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 094: athrow
      // 095: return
      // 096: aload 4
      // 098: lload 2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46817 ]
      // 09c: lcmp
      // 09d: ifge 107
      // 0a0: aload 12
      // 0a2: ifnull 107
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46818 ]
      // 0a8: lload 2
      // 0a9: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5499 ]
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46819 ]
      // 0bb: lload 2
      // 0bc: lxor
      // 0bd: invokedynamic j (IJ)I bsm=dev/krypton/8o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: if_icmpne 0fe
      // 0c5: aload 0
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46820 ]
      // 0c9: lload 2
      // 0ca: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: lload 5
      // 0d1: iload 7
      // 0d3: i2s
      // 0d4: bipush 2
      // 0d5: anewarray 129
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46821 ]
      // 0ec: lload 2
      // 0ed: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aload 12
      // 0f4: ifnonnull 1a5
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: aload 4
      // 100: goto 107
      // 103: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 106: athrow
      // 107: aload 12
      // 109: ifnull 163
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46822 ]
      // 10f: lload 2
      // 110: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5500 ]
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46823 ]
      // 11b: lload 2
      // 11c: lxor
      // 11d: invokedynamic j (IJ)I bsm=dev/krypton/8o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: if_icmpne 15a
      // 125: goto 12c
      // 128: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12b: athrow
      // 12c: aload 0
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46824 ]
      // 130: lload 2
      // 131: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: lload 8
      // 138: bipush 1
      // 139: anewarray 129
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46825 ]
      // 148: lload 2
      // 149: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 12
      // 150: ifnonnull 1a5
      // 153: goto 15a
      // 156: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: aload 4
      // 15c: goto 163
      // 15f: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 162: athrow
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46826 ]
      // 166: lload 2
      // 167: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5501 ]
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46827 ]
      // 172: lload 2
      // 173: lxor
      // 174: invokedynamic j (IJ)I bsm=dev/krypton/8o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: if_icmpne 1a5
      // 17c: aload 0
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46828 ]
      // 180: lload 2
      // 181: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: lload 10
      // 188: bipush 1
      // 189: anewarray 129
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46829 ]
      // 198: lload 2
      // 199: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: goto 1a5
      // 1a1: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a4: athrow
      // 1a5: return
   }

   @Override
   public void _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_11909
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46830 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46831 ]
      // 01d: land
      // 01e: lstore 5
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46832 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46833 ]
      // 028: land
      // 029: dup2
      // 02a: bipush 16
      // 02c: lushr
      // 02d: lstore 7
      // 02f: dup2
      // 030: bipush 48
      // 032: lshl
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 9
      // 039: pop2
      // 03a: dup2
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46834 ]
      // 03e: lxor
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46835 ]
      // 042: land
      // 043: lstore 10
      // 045: dup2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46836 ]
      // 049: lxor
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46837 ]
      // 04d: land
      // 04e: lstore 12
      // 050: pop2
      // 051: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 054: astore 14
      // 056: aload 0
      // 057: aload 4
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46838 ]
      // 05c: lload 2
      // 05d: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: lload 5
      // 064: dup2_x2
      // 065: pop2
      // 066: aload 4
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46839 ]
      // 06b: lload 2
      // 06c: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: bipush 3
      // 072: anewarray 129
      // 075: dup_x2
      // 076: dup_x2
      // 077: pop
      // 078: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07b: bipush 2
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x2
      // 07f: dup_x2
      // 080: pop
      // 081: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 084: bipush 1
      // 085: swap
      // 086: aastore
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46840 ]
      // 093: lload 2
      // 094: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 14
      // 09b: ifnull 0c8
      // 09e: ifne 0a9
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: return
      // 0a9: aload 4
      // 0ab: lload 2
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46841 ]
      // 0af: lcmp
      // 0b0: ifgt 169
      // 0b3: aload 14
      // 0b5: ifnull 169
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46842 ]
      // 0bb: lload 2
      // 0bc: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: ifne 160
      // 0cb: aload 0
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46843 ]
      // 0cf: lload 2
      // 0d0: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/5M; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46844 ]
      // 0d8: lload 2
      // 0d9: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46845 ]
      // 0e1: lload 2
      // 0e2: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 0
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46846 ]
      // 0eb: lload 2
      // 0ec: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 0
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46847 ]
      // 0f5: lload 2
      // 0f6: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: lload 10
      // 0fd: dup2_x1
      // 0fe: pop2
      // 0ff: aload 0
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46848 ]
      // 103: lload 2
      // 104: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5502 ]
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46849 ]
      // 10f: lload 2
      // 110: lxor
      // 111: invokedynamic j (IJ)I bsm=dev/krypton/8o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: iadd
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46850 ]
      // 11b: lload 2
      // 11c: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: bipush 5
      // 122: anewarray 129
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12a: bipush 4
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 3
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13a: bipush 2
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 1
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46851 ]
      // 14e: lload 2
      // 14f: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 14
      // 156: ifnonnull 202
      // 159: goto 160
      // 15c: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15f: athrow
      // 160: aload 4
      // 162: goto 169
      // 165: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46852 ]
      // 16c: lload 2
      // 16d: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46853 ]
      // 175: lload 2
      // 176: lcmp
      // 177: iflt 1ca
      // 17a: aload 14
      // 17c: ifnull 1ca
      // 17f: bipush 1
      // 180: if_icmpne 1b8
      // 183: goto 18a
      // 186: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 189: athrow
      // 18a: aload 0
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46854 ]
      // 18e: lload 2
      // 18f: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: lload 12
      // 196: bipush 1
      // 197: anewarray 129
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: pop
      // 19d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a0: bipush 0
      // 1a1: swap
      // 1a2: aastore
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46855 ]
      // 1a6: lload 2
      // 1a7: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 14
      // 1ae: ifnonnull 202
      // 1b1: goto 1b8
      // 1b4: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b7: athrow
      // 1b8: aload 4
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46856 ]
      // 1bd: lload 2
      // 1be: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: goto 1ca
      // 1c6: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c9: athrow
      // 1ca: bipush 2
      // 1cb: if_icmpne 202
      // 1ce: aload 0
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46857 ]
      // 1d2: lload 2
      // 1d3: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: lload 7
      // 1da: iload 9
      // 1dc: i2s
      // 1dd: bipush 2
      // 1de: anewarray 129
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e6: bipush 1
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x2
      // 1ea: dup_x2
      // 1eb: pop
      // 1ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ef: bipush 0
      // 1f0: swap
      // 1f1: aastore
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46858 ]
      // 1f5: lload 2
      // 1f6: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: goto 202
      // 1fe: invokestatic dev/krypton/8o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 201: athrow
      // 202: return
   }

   @Override
   protected Object _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",46859>()) & (long)Constants.cl<"c",46860>();
      return c<"Î">(c<"µ">(this, (long)Constants.cl<"c",46861>(), var2), new Object[]{var4}, (long)Constants.cl<"c",46862>(), var2);
   }

   static {
      b();
      long var0 = a ^ 8362821706419L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[16];
      int var5 = 0;
      String var6 = "EM\u0010KTu¸m\u0006Zf¬B\u0094Ï\u00ad\u007fÏµ\u0098\u0001·z|\u007fç$ïìC{ÓÅ\u0081èëI\u0099±px¾\"\u001cf\b\u0082\u000b6\u0092æ\u0085\u001dNºÏ;§ÊQiÂL³\t¨|Z\u0086ÚÔ®G\u0089\u0011]®´©áFyr÷?ãíQ+º§\u0010í«½#ÓG©C\u0086\u008bø\u001fwè\u008bW)\\+\u0082";
      int var7 = "EM\u0010KTu¸m\u0006Zf¬B\u0094Ï\u00ad\u007fÏµ\u0098\u0001·z|\u007fç$ïìC{ÓÅ\u0081èëI\u0099±px¾\"\u001cf\b\u0082\u000b6\u0092æ\u0085\u001dNºÏ;§ÊQiÂL³\t¨|Z\u0086ÚÔ®G\u0089\u0011]®´©áFyr÷?ãíQ+º§\u0010í«½#ÓG©C\u0086\u008bø\u001fwè\u008bW)\\+\u0082"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     d = var8;
                     e = new Integer[16];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0094È\u0091¢\bºõhå\u0019KV(\u0095Ú\u0014";
                  var7 = "\u0094È\u0091¢\bºõhå\u0019KV(\u0095Ú\u0014".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",46863>()) ^ (int)Constants.ci<"c",5503>();
      if (e[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = d[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28628>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28629>()),
                  new IvParameterSpec(new byte[8])
               };
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",28630>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5504>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5505>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5506>()) << 8
            | var10[7] & (int)Constants.ci<"c",5507>();
         e[var3] = var15;
      }

      return e[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",28631>() + (String)Constants.cs<"c",28632>() + var1 + (String)Constants.cs<"c",28633>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 63;
               case 1 -> 3;
               case 2 -> 27;
               case 3 -> 5;
               case 4 -> 30;
               case 5 -> 8;
               case 6 -> 51;
               case 7 -> 9;
               case 8 -> 18;
               case 9 -> 4;
               case 10 -> 15;
               case 11 -> 17;
               case 12 -> 56;
               case 13 -> 48;
               case 14 -> 33;
               case 15 -> 44;
               case 16 -> 34;
               case 17 -> 49;
               case 18 -> 13;
               case 19 -> 14;
               case 20 -> 42;
               case 21 -> 29;
               case 22 -> 24;
               case 23 -> 28;
               case 24 -> 38;
               case 25 -> 16;
               case 26 -> 41;
               case 27 -> 50;
               case 28 -> 53;
               case 29 -> 0;
               case 30 -> 62;
               case 31 -> 32;
               case 32 -> 58;
               case 33 -> 59;
               case 34 -> 37;
               case 35 -> 54;
               case 36 -> 10;
               case 37 -> 57;
               case 38 -> 55;
               case 39 -> 21;
               case 40 -> 11;
               case 41 -> 40;
               case 42 -> 31;
               case 43 -> 61;
               case 44 -> 22;
               case 45 -> 25;
               case 46 -> 46;
               case 47 -> 23;
               case 48 -> 26;
               case 49 -> 19;
               case 50 -> 20;
               case 51 -> 7;
               case 52 -> 52;
               case 53 -> 36;
               case 54 -> 45;
               case 55 -> 1;
               case 56 -> 12;
               case 57 -> 39;
               case 58 -> 35;
               case 59 -> 60;
               case 60 -> 2;
               case 61 -> 6;
               case 62 -> 47;
               default -> 43;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = j;
      j[0] = (String)Constants.cs<"c",28634>();
      var10000[1] = (String)Constants.cs<"c",28635>();
      var10000[2] = (String)Constants.cs<"c",28636>();
      var10000[3] = (String)Constants.cs<"c",28637>();
      var10000[4] = void.class;
      k[4] = (String)Constants.cs<"c",28638>();
      var10000[5] = (String)Constants.cs<"c",28639>();
      var10000[6] = int.class;
      k[6] = (String)Constants.cs<"c",28640>();
      var10000[7] = (String)Constants.cs<"c",28641>();
      var10000[8] = (String)Constants.cs<"c",28642>();
      var10000[9] = (String)Constants.cs<"c",28643>();
      var10000[10] = (String)Constants.cs<"c",28644>();
      var10000[11] = double.class;
      k[11] = (String)Constants.cs<"c",28645>();
      var10000[12] = (String)Constants.cs<"c",28646>();
      var10000[13] = (String)Constants.cs<"c",28647>();
      var10000[14] = (String)Constants.cs<"c",28648>();
      var10000[15] = (String)Constants.cs<"c",28649>();
      var10000[16] = (String)Constants.cs<"c",28650>();
      var10000[17] = (String)Constants.cs<"c",28651>();
      var10000[18] = boolean.class;
      k[18] = (String)Constants.cs<"c",28652>();
      var10000[19] = (String)Constants.cs<"c",28653>();
      var10000[20] = (String)Constants.cs<"c",28654>();
      var10000[21] = (String)Constants.cs<"c",28655>();
      var10000[22] = (String)Constants.cs<"c",28656>();
      var10000[23] = (String)Constants.cs<"c",28657>();
      var10000[24] = (String)Constants.cs<"c",28658>();
      var10000[25] = (String)Constants.cs<"c",28659>();
      var10000[26] = (String)Constants.cs<"c",28660>();
      var10000[27] = (String)Constants.cs<"c",28661>();
      var10000[28] = (String)Constants.cs<"c",28662>();
      var10000[29] = (String)Constants.cs<"c",28663>();
      var10000[30] = (String)Constants.cs<"c",28664>();
      var10000[31] = (String)Constants.cs<"c",28665>();
      var10000[32] = (String)Constants.cs<"c",28666>();
      var10000[33] = (String)Constants.cs<"c",28667>();
      var10000[34] = (String)Constants.cs<"c",28668>();
      var10000[35] = (String)Constants.cs<"c",28669>();
      var10000[36] = (String)Constants.cs<"c",28670>();
      var10000[37] = (String)Constants.cs<"c",28671>();
      var10000[38] = (String)Constants.cs<"c",28672>();
      var10000[39] = (String)Constants.cs<"c",28673>();
      var10000[40] = (String)Constants.cs<"c",28674>();
      var10000[41] = (String)Constants.cs<"c",28675>();
      var10000[42] = (String)Constants.cs<"c",28676>();
      var10000[43] = (String)Constants.cs<"c",28677>();
      var10000[44] = (String)Constants.cs<"c",28678>();
      var10000[45] = (String)Constants.cs<"c",28679>();
      var10000[46] = (String)Constants.cs<"c",28680>();
      var10000[47] = (String)Constants.cs<"c",28681>();
      var10000[48] = (String)Constants.cs<"c",28682>();
      var10000[49] = (String)Constants.cs<"c",28683>();
      var10000[50] = (String)Constants.cs<"c",28684>();
      var10000[51] = (String)Constants.cs<"c",28685>();
      var10000[52] = (String)Constants.cs<"c",28686>();
      var10000[53] = (String)Constants.cs<"c",28687>();
      var10000[54] = (String)Constants.cs<"c",28688>();
      var10000[55] = (String)Constants.cs<"c",28689>();
      var10000[56] = (String)Constants.cs<"c",28690>();
      var10000[57] = (String)Constants.cs<"c",28691>();
      var10000[58] = (String)Constants.cs<"c",28692>();
      var10000[59] = (String)Constants.cs<"c",28693>();
      var10000[60] = (String)Constants.cs<"c",28694>();
      var10000[61] = (String)Constants.cs<"c",28695>();
      var10000[62] = (String)Constants.cs<"c",28696>();
      var10000[63] = (String)Constants.cs<"c",28697>();
      var10000[64] = (String)Constants.cs<"c",28698>();
      var10000[65] = (String)Constants.cs<"c",28699>();
      var10000[66] = (String)Constants.cs<"c",28700>();
      var10000[67] = (String)Constants.cs<"c",28701>();
      var10000[68] = (String)Constants.cs<"c",28702>();
      var10000[69] = (String)Constants.cs<"c",28703>();
      var10000[70] = (String)Constants.cs<"c",28704>();
      var10000[71] = (String)Constants.cs<"c",28705>();
      var10000[72] = (String)Constants.cs<"c",28706>();
      var10000[73] = (String)Constants.cs<"c",28707>();
      var10000[74] = (String)Constants.cs<"c",28708>();
      var10000[75] = (String)Constants.cs<"c",28709>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",28710>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28711>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",46864>(), 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",28712>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46865>(), 0L);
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
                     j[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",28713>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28714>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28715>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46866>(), 0L);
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
         if (var8 != 181 && var8 != 202 && var8 != (int)Constants.ci<"c",5508>() && var8 != 214) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == (int)Constants.ci<"c",5509>()) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28716>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28717>()))
            .append((String)Constants.cs<"c",28718>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",28719>() + (String)Constants.cs<"c",28720>() + var1 + (String)Constants.cs<"c",28721>() + var2.toString(), var5
         );
      }
   }
}
